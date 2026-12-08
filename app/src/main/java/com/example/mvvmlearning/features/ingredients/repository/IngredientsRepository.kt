package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.model.Ingredient

interface IngredientsRepository {
    suspend fun getIngredients(listId: Int): List<Ingredient>
    suspend fun addIngredient(listId: Int, name: String)
    suspend fun deleteIngredient(listId: Int, id: Int)
    suspend fun setBought(listId: Int, id: Int, isBought: Boolean)
    suspend fun moveIngredient(id: Int, sourceListId: Int, destinationListId: Int): Boolean

    suspend fun clearBoughtIngredients(listId: Int)

    suspend fun getUnboughtIngredients(listId: Int): List<Ingredient>
    suspend fun getBoughtIngredients(listId: Int): List<Ingredient>
}
