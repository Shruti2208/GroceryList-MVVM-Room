package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.database.IngredientDao
import com.example.mvvmlearning.features.ingredients.model.Ingredient

class IngredientsRepositoryImpl(
    private val dao: IngredientDao,
) : IngredientsRepository {

    override suspend fun getIngredients(listId: Int): List<Ingredient> {
        return dao.getIngredients(listId)
    }

    override suspend fun addIngredient(listId: Int, name: String) {
        dao.insertIngredient(Ingredient(name = name, listId = listId))
    }

    override suspend fun deleteIngredient(listId: Int, id: Int) {
        dao.deleteIngredient(listId, id)
    }

    override suspend fun setBought(listId: Int, id: Int, isBought: Boolean) {
        dao.setBought(listId, id, isBought)
    }

    override suspend fun moveIngredient(id: Int, sourceListId: Int, destinationListId: Int): Boolean {
        return dao.moveIngredient(id, sourceListId, destinationListId) == 1
    }

    override suspend fun clearBoughtIngredients(listId: Int) {
        dao.clearBoughtIngredients(listId)
    }

    override suspend fun getUnboughtIngredients(listId: Int): List<Ingredient> {
        return dao.getUnboughtIngredients(listId)
    }

    override suspend fun getBoughtIngredients(listId: Int): List<Ingredient> {
        return dao.getBoughtIngredients(listId)
    }

}
