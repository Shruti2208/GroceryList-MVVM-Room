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
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal const val LIST_ID_ARG = "listId"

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
    private val listId = checkNotNull(savedStateHandle.get<Int>(LIST_ID_ARG))
    private val database = DatabaseProvider.getDatabase(application)
    private val repo: IngredientsRepository = IngredientsRepositoryImpl(database.ingredientDao())
    private val ingredientUseCase = ManageIngredientsUseCase(repo)
    private val listsRepository = ShoppingListsRepository(database.shoppingListDao())

    // Keep database actions and refreshes in order, including rapid taps.
    private val updateMutex = Mutex()
    private var loadDestinationsJob: Job? = null

    var itemsList by mutableStateOf(emptyList<Ingredient>())
        private set

    var selectedFilter by mutableStateOf(IngredientFilter.ALL)
        private set

    var hasBoughtItems by mutableStateOf(false)
        private set

    var shoppingList by mutableStateOf<ShoppingList?>(null)
        private set

    var isLoadingList by mutableStateOf(true)
        private set

    var moveIngredientState by mutableStateOf<MoveIngredientUiState?>(null)
        private set

    init {
        viewModelScope.launch {
            try {
                shoppingList = listsRepository.getList(listId)
                if (shoppingList != null) refreshItems()
            } catch (_: SQLiteException) {
                shoppingList = null
            } finally {
                isLoadingList = false
            }
        }
    }

    fun selectFilter(filter: IngredientFilter) {
        updateList { selectedFilter = filter }
    }

    fun addItem(text: String) {
        updateList { ingredientUseCase.addItem(listId, text) }
    }

    fun removeItem(id: Int) {
        updateList { ingredientUseCase.removeItem(listId, id) }
    }

    fun setBought(id: Int, isBought: Boolean) {
        updateList { ingredientUseCase.setBought(listId, id, isBought) }
    }

    fun clearBought() {
        updateList { ingredientUseCase.clearBought(listId) }
    }

    fun openMovePicker(ingredient: Ingredient) {
        if (ingredient.listId != listId || moveIngredientState != null) return

        val picker = MoveIngredientUiState(ingredient)
        moveIngredientState = picker
        loadDestinationsJob = viewModelScope.launch {
            try {
                val destinations = listsRepository.getLists().filter { it.id != listId }
                moveIngredientState = picker.copy(destinations = destinations, isLoading = false)
            } catch (_: SQLiteException) {
                moveIngredientState = picker.copy(isLoading = false, error = R.string.move_lists_load_failed)
            }
        }
    }

    fun dismissMovePicker() {
        if (moveIngredientState?.isMoving == true) return
        loadDestinationsJob?.cancel()
        moveIngredientState = null
    }

    fun moveIngredient(destinationListId: Int) {
        val picker = moveIngredientState ?: return
        if (picker.isMoving || picker.destinations.none { it.id == destinationListId }) return

        moveIngredientState = picker.copy(isMoving = true, error = null)
        viewModelScope.launch {
            updateMutex.withLock {
                val moved = try {
                    ingredientUseCase.moveItem(picker.ingredient.id, listId, destinationListId)
                } catch (_: SQLiteException) {
                    false
                }
                if (moved) {
                    moveIngredientState = null
                    refreshItems()
                } else {
                    moveIngredientState = picker.copy(error = R.string.move_item_failed)
                }
            }
        }
    }

    private fun updateList(action: suspend () -> Unit) {
        viewModelScope.launch {
            updateMutex.withLock {
                action()
                refreshItems()
            }
        }
    }

    private suspend fun refreshItems() {
        itemsList = when (selectedFilter) {
            IngredientFilter.ALL -> repo.getIngredients(listId)
            IngredientFilter.TO_BUY -> repo.getUnboughtIngredients(listId)
            IngredientFilter.BOUGHT -> repo.getBoughtIngredients(listId)
        }
        hasBoughtItems = repo.getBoughtIngredients(listId).isNotEmpty()
    }
}
