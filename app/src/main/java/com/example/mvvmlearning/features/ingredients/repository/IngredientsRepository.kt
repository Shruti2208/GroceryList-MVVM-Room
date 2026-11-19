package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.model.Ingredient

interface IngredientsRepository {
    suspend fun getIngredients(): List<Ingredient>
    suspend fun addIngredient(name: String)
    suspend fun deleteIngredient(id: Int)
    suspend fun setBought(id: Int, isBought: Boolean)

    suspend fun clearBoughtIngredients()

    suspend fun getUnboughtIngredients(): List<Ingredient>
    suspend fun getBoughtIngredients(): List<Ingredient>
}
