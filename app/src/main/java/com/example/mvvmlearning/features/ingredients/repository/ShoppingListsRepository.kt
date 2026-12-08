package com.example.mvvmlearning.features.ingredients.repository

import com.example.mvvmlearning.features.ingredients.database.ShoppingListDao
import com.example.mvvmlearning.features.ingredients.model.ShoppingList

class ShoppingListsRepository(private val dao: ShoppingListDao) {
    suspend fun getLists(): List<ShoppingList> = dao.getShoppingLists()

    suspend fun getList(id: Int): ShoppingList? = dao.getShoppingList(id)

    suspend fun createList(name: String): ShoppingList {
        val list = ShoppingList(name = name)
        val id = dao.insertShoppingList(list)
        return list.copy(id = id.toInt())
    }
}
