package com.example.mvvmlearning.features.ingredients.ui

import android.app.Application
import android.database.sqlite.SQLiteException
import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.database.DatabaseProvider
import com.example.mvvmlearning.features.ingredients.model.ShoppingList
import com.example.mvvmlearning.features.ingredients.repository.ShoppingListsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

/** The list picker state, including the create form and its loading or validation feedback. */
data class ShoppingListsUiState(
    val lists: List<ShoppingList> = emptyList(),
    val draft: String = "",
    val isLoading: Boolean = false,
    val loadFailed: Boolean = false,
    val isSaving: Boolean = false,
    @get:StringRes val nameError: Int? = null,
)
@HiltViewModel
class ShoppingListsViewModel @Inject constructor(
private val repository: ShoppingListsRepository,
) : ViewModel() {

    var uiState by mutableStateOf(ShoppingListsUiState())
        private set

    init {
        loadLists()
    }

    fun loadLists() {
        // Avoid a refresh while list creation is updating the same collection.
        if (uiState.isLoading || uiState.isSaving) return

        uiState = uiState.copy(isLoading = true, loadFailed = false)
        viewModelScope.launch {
            try {
                uiState = uiState.copy(lists = repository.getLists(), isLoading = false)
            } catch (_: SQLiteException) {
                uiState = uiState.copy(isLoading = false, loadFailed = true)
            }
        }
    }

    fun onNameChanged(name: String) {
        uiState = uiState.copy(draft = name, nameError = null)
    }

    fun createList() {
        // Guard against repeated taps and wait until the picker has finished its initial load.
        if (uiState.isLoading || uiState.loadFailed || uiState.isSaving) return

        val name = uiState.draft.trim()
        if (name.isEmpty()) {
            uiState = uiState.copy(nameError = R.string.list_name_required)
            return
        }

        uiState = uiState.copy(isSaving = true, nameError = null)
        viewModelScope.launch {
            try {
                val list = repository.createList(name)
                // The repository returns the persisted row, so it can be added to the picker immediately.
                uiState = uiState.copy(lists = uiState.lists + list, draft = "", isSaving = false)
            } catch (_: SQLiteException) {
                uiState = uiState.copy(isSaving = false, nameError = R.string.list_save_failed)
            }
        }
    }
}
