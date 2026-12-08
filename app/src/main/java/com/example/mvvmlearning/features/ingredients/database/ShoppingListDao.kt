package com.example.mvvmlearning.features.ingredients.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.mvvmlearning.features.ingredients.model.ShoppingList

@Dao
interface ShoppingListDao {
    // Room returns the generated ID so the picker can open the saved list.
    @Insert
    suspend fun insertShoppingList(shoppingList: ShoppingList): Long

    @Query("SELECT * FROM shopping_lists ORDER BY id ASC")
    suspend fun getShoppingLists(): List<ShoppingList>

    @Query("SELECT * FROM shopping_lists WHERE id = :id")
    suspend fun getShoppingList(id: Int): ShoppingList?
}
