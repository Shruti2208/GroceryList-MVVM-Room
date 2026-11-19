package com.example.mvvmlearning.features.ingredients.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmlearning.features.ingredients.database.DatabaseProvider
import com.example.mvvmlearning.features.ingredients.model.Ingredient
import com.example.mvvmlearning.features.ingredients.model.IngredientFilter
import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepository
import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepositoryImpl
import com.example.mvvmlearning.features.ingredients.usecase.ManageIngredientsUseCase
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class IngredientsViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DatabaseProvider.getDatabase(application)
    private val repo: IngredientsRepository = IngredientsRepositoryImpl(database.ingredientDao())
    private val ingredientUseCase = ManageIngredientsUseCase(repo)

    // Keep database actions and refreshes in order, including rapid taps.
    private val updateMutex = Mutex()

    var itemsList by mutableStateOf(emptyList<Ingredient>())
        private set

    var selectedFilter by mutableStateOf(IngredientFilter.ALL)
        private set

    var hasBoughtItems by mutableStateOf(false)
        private set

    init {
        updateList {}
    }

    fun selectFilter(filter: IngredientFilter) {
        updateList { selectedFilter = filter }
    }

    fun addItem(text: String) {
        updateList { ingredientUseCase.addItem(text) }
    }

    fun removeItem(id: Int) {
        updateList { ingredientUseCase.removeItem(id) }
    }

    fun setBought(id: Int, isBought: Boolean) {
        updateList { ingredientUseCase.setBought(id, isBought) }
    }

    fun clearBought() {
        updateList { ingredientUseCase.clearBought() }
    }

    private fun updateList(action: suspend () -> Unit) {
        viewModelScope.launch {
            updateMutex.withLock {
                action()
                itemsList = when (selectedFilter) {
                    IngredientFilter.ALL -> repo.getIngredients()
                    IngredientFilter.TO_BUY -> repo.getUnboughtIngredients()
                    IngredientFilter.BOUGHT -> repo.getBoughtIngredients()
                }
                hasBoughtItems = repo.getBoughtIngredients().isNotEmpty()
            }
        }
    }
}
