package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.model.Ingredient
import kotlinx.coroutines.flow.Flow

/** The grocery operations available to the feature. Every read and write is scoped to a list. */
interface IngredientsRepository {
    fun observeIngredients(listId: Int): Flow<List<Ingredient>>
    suspend fun addIngredient(listId: Int, name: String)
    suspend fun deleteIngredient(listId: Int, id: Int)
    suspend fun setBought(listId: Int, id: Int, isBought: Boolean)
    suspend fun moveIngredient(id: Int, sourceListId: Int, destinationListId: Int): Boolean

    suspend fun clearBoughtIngredients(listId: Int)
}
