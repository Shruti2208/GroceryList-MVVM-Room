package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.database.IngredientDao
import com.example.mvvmlearning.features.ingredients.model.Ingredient

class IngredientsRepositoryImpl(
    private val dao: IngredientDao,
) : IngredientsRepository {

    override suspend fun getIngredients(): List<Ingredient> {
        return dao.getIngredients()
    }

    override suspend fun addIngredient(name: String) {
        dao.insertIngredient(Ingredient(name = name))
    }

    override suspend fun deleteIngredient(id: Int) {
        dao.deleteIngredient(id)
    }

    override suspend fun setBought(id: Int, isBought: Boolean) {
        dao.setBought(id, isBought)
    }

    override suspend fun clearBoughtIngredients() {
        dao.clearBoughtIngredients()
    }

    override suspend fun getUnboughtIngredients(): List<Ingredient> {
        return dao.getUnboughtIngredients()
    }

    override suspend fun getBoughtIngredients(): List<Ingredient> {
        return dao.getBoughtIngredients()
    }

}
