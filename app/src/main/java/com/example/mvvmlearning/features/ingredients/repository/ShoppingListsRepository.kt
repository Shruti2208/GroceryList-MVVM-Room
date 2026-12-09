package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.database.ShoppingListDao
import com.example.mvvmlearning.features.ingredients.model.ShoppingList
import jakarta.inject.Inject

/** Loads and creates the named lists shown in the picker and move dialog. */

class ShoppingListsRepository @Inject constructor (private val dao: ShoppingListDao) {
    suspend fun getLists(): List<ShoppingList> = dao.getShoppingLists()

    suspend fun getList(id: Int): ShoppingList? = dao.getShoppingList(id)

    suspend fun createList(name: String): ShoppingList {
        val list = ShoppingList(name = name)
        val id = dao.insertShoppingList(list)
        // Return the saved list with its generated ID so the picker can append it directly.
        return list.copy(id = id.toInt())
    }
}
