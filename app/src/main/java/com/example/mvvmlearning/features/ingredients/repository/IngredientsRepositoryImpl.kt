package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.database.IngredientDao
import com.example.mvvmlearning.features.ingredients.model.Ingredient
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Implements the grocery repository using Room's generated DAO. */
class IngredientsRepositoryImpl @Inject constructor(
    private val dao: IngredientDao,
) : IngredientsRepository {

    override fun observeIngredients(listId: Int): Flow<List<Ingredient>> {
        return dao.observeIngredients(listId)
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
        // Room returns the number of changed rows. A stale or same-list move changes zero rows.
        return dao.moveIngredient(id, sourceListId, destinationListId) == 1
    }

    override suspend fun clearBoughtIngredients(listId: Int) {
        dao.clearBoughtIngredients(listId)
    }
}
