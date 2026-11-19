package com.example.mvvmlearning.features.ingredients.usecase

import com.example.mvvmlearning.features.ingredients.model.Ingredient
import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepository

class ManageIngredientsUseCase(private val repo: IngredientsRepository) {

    suspend fun addItem(text: String): List<Ingredient> {
        repo.addIngredient(text)
        return repo.getIngredients()
    }

    suspend fun removeItem(id: Int) : List<Ingredient>{
        repo.deleteIngredient(id)
        return repo.getIngredients()

    }

    suspend fun setBought(id: Int, isBought: Boolean): List<Ingredient> {
        repo.setBought(id, isBought)
        return repo.getIngredients()
    }

    suspend fun clearBought(): List<Ingredient> {
        repo.clearBoughtIngredients()
        return repo.getIngredients()
    }
}
