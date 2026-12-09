package com.example.mvvmlearning.features.ingredients.ui

import android.app.Application
import android.database.sqlite.SQLiteException
import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.database.DatabaseProvider
import com.example.mvvmlearning.features.ingredients.model.Ingredient
import com.example.mvvmlearning.features.ingredients.model.IngredientFilter
import com.example.mvvmlearning.features.ingredients.model.ShoppingList
import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepository
import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepositoryImpl
import com.example.mvvmlearning.features.ingredients.repository.ShoppingListsRepository
import com.example.mvvmlearning.features.ingredients.usecase.ManageIngredientsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal const val LIST_ID_ARG = "listId"

/** The rows, controls, and overall shopping progress rendered by the grocery screen. */
data class IngredientsUiState(
    val searchText: String = "",
    val selectedFilter: IngredientFilter = IngredientFilter.ALL,
    val visibleItems: List<Ingredient> = emptyList(),
    val sortAlphabetically: Boolean = false,
    val boughtCount: Int = 0,
    val totalCount: Int = 0,
    val isLoading: Boolean = true,
    val loadFailed: Boolean = false,
) {
    val hasBoughtItems: Boolean get() = boughtCount > 0
}

/** The selected grocery, available destinations, and status of its move dialog. */
data class MoveIngredientUiState(
    val ingredient: Ingredient,
    val destinations: List<ShoppingList> = emptyList(),
    val isLoading: Boolean = true,
    val isMoving: Boolean = false,
    @get:StringRes val error: Int? = null,
)

class IngredientsViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle,
) : AndroidViewModel(application) {
    // The navigation argument scopes both observation and writes to the open list.
    private val listId = checkNotNull(savedStateHandle.get<Int>(LIST_ID_ARG))
    private val database = DatabaseProvider.getDatabase(application)
    private val repo: IngredientsRepository = IngredientsRepositoryImpl(database.ingredientDao())
    private val ingredientUseCase = ManageIngredientsUseCase(repo)
    private val listsRepository = ShoppingListsRepository(database.shoppingListDao())

    // Keep database writes in order, including rapid taps.
    private val writeMutex = Mutex()
    private var loadDestinationsJob: Job? = null

    private val searchText = MutableStateFlow("")
    private val selectedFilter = MutableStateFlow(IngredientFilter.ALL)
    private val sortAlphabetically = MutableStateFlow(false)
    private val groceryResults = repo.observeIngredients(listId)
        .map { Result.success(it) }
        .catch { error ->
            // Give Compose a load error state if SQLite cannot read the list.
            if (error !is SQLiteException) throw error
            emit(Result.failure(error))
        }

    // Combine reuses the latest Room result when only the search, filter, or sort setting changes.
    val uiState: StateFlow<IngredientsUiState> = combine(
        groceryResults,
        searchText,
        selectedFilter,
        sortAlphabetically,
    ) { result, text, filter, sortAZ ->
        val groceries = result.getOrDefault(emptyList())
        val query = text.trim()
        val visibleItems = groceries.filter { item ->
            val matchesFilter = when (filter) {
                IngredientFilter.ALL -> true
                IngredientFilter.TO_BUY -> !item.isBought
                IngredientFilter.BOUGHT -> item.isBought
            }
            matchesFilter && item.name.contains(query, ignoreCase = true)
        }
        IngredientsUiState(
            searchText = text,
            selectedFilter = filter,
            sortAlphabetically = sortAZ,
            visibleItems = if (sortAZ) {
                visibleItems.sortedBy { it.name.lowercase() }
            } else {
                visibleItems
            },
            // Progress describes the entire open list, including groceries hidden by the search or filter.
            boughtCount = groceries.count { it.isBought },
            totalCount = groceries.size,
            isLoading = false,
            loadFailed = result.isFailure,
        )
    }.stateIn(
        scope = viewModelScope,
        // Keep observation alive briefly if Compose stops collecting during a configuration change.
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = IngredientsUiState(),
    )

    var shoppingList by mutableStateOf<ShoppingList?>(null)
        private set

    var isLoadingList by mutableStateOf(true)
        private set

    var moveIngredientState by mutableStateOf<MoveIngredientUiState?>(null)
        private set

    init {
        viewModelScope.launch {
            shoppingList = try { // Load the list name and confirm the route points to a saved list.
                listsRepository.getList(listId)
            } catch (_: SQLiteException) {
                null
            } finally {
                isLoadingList = false
            }
        }
    }

    fun onSearchTextChanged(text: String) {
        searchText.value = text
    }

    fun selectFilter(filter: IngredientFilter) {
        selectedFilter.value = filter
    }

    fun onSortChanged(enabled: Boolean) {
        sortAlphabetically.value = enabled
    }

    fun addItem(text: String) {
        writeIngredients { ingredientUseCase.addItem(listId, text) }
    }

    fun removeItem(id: Int) {
        writeIngredients { ingredientUseCase.removeItem(listId, id) }
    }

    fun setBought(id: Int, isBought: Boolean) {
        writeIngredients { ingredientUseCase.setBought(listId, id, isBought) }
    }

    fun clearBought() {
        writeIngredients { ingredientUseCase.clearBought(listId) }
    }

    fun openMovePicker(ingredient: Ingredient) {
        if (ingredient.listId != listId || moveIngredientState != null) return

        val picker = MoveIngredientUiState(ingredient)
        moveIngredientState = picker
        loadDestinationsJob = viewModelScope.launch {
            try {
                // The picker offers other lists only. The current list is the source.
                val destinations = listsRepository.getLists().filter { it.id != listId }
                moveIngredientState = picker.copy(destinations = destinations, isLoading = false)
            } catch (_: SQLiteException) {
                moveIngredientState = picker.copy(isLoading = false, error = R.string.move_lists_load_failed)
            }
        }
    }

    fun dismissMovePicker() {
        if (moveIngredientState?.isMoving == true) return
        // Cancel a pending read so a dismissed picker stays closed when it finishes.
        loadDestinationsJob?.cancel()
        moveIngredientState = null
    }

    fun moveIngredient(destinationListId: Int) {
        val picker = moveIngredientState ?: return
        if (picker.isMoving || picker.destinations.none { it.id == destinationListId }) return

        moveIngredientState = picker.copy(isMoving = true, error = null)
        viewModelScope.launch {
            writeMutex.withLock {
                val moved = try {
                    ingredientUseCase.moveItem(picker.ingredient.id, listId, destinationListId)
                } catch (_: SQLiteException) {
                    false
                }
                if (moved) {
                    // Room emits the new source list after the move, so closing the dialog is enough here.
                    moveIngredientState = null
                } else {
                    moveIngredientState = picker.copy(error = R.string.move_item_failed)
                }
            }
        }
    }

    private fun writeIngredients(action: suspend () -> Unit) {
        viewModelScope.launch {
            writeMutex.withLock { action() }
        }
    }
}
