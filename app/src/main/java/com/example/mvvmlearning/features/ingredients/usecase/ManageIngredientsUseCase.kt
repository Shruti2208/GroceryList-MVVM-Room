package com.example.mvvmlearning.features.ingredients.usecase

import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepository
import javax.inject.Inject

/** Handles grocery write actions from the ViewModel. Room delivers the resulting rows through the read flow. */
class ManageIngredientsUseCase @Inject constructor(private val repo: IngredientsRepository) {

    suspend fun addItem(listId: Int, text: String) {
        repo.addIngredient(listId, text)
    }

    suspend fun removeItem(listId: Int, id: Int) {
        repo.deleteIngredient(listId, id)
    }

    suspend fun setBought(listId: Int, id: Int, isBought: Boolean) {
        repo.setBought(listId, id, isBought)
    }

    suspend fun moveItem(id: Int, sourceListId: Int, destinationListId: Int): Boolean {
        return repo.moveIngredient(id, sourceListId, destinationListId)
    }

    suspend fun clearBought(listId: Int) {
        repo.clearBoughtIngredients(listId)
    }
}
