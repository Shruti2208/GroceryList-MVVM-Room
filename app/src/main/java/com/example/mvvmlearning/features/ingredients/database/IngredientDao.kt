package com.example.mvvmlearning.features.ingredients.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.mvvmlearning.features.ingredients.model.Ingredient

@Dao
interface IngredientDao {
    @Insert
    suspend fun insertIngredient(ingredient: Ingredient)

    @Query("SELECT * FROM ingredients WHERE listId = :listId ORDER BY id ASC")
    suspend fun getIngredients(listId: Int): List<Ingredient>

    @Query("DELETE FROM ingredients WHERE listId = :listId AND id = :id")
    suspend fun deleteIngredient(listId: Int, id: Int)

    @Query("UPDATE ingredients SET isBought = :isBought WHERE listId = :listId AND id = :id")
    suspend fun setBought(listId: Int, id: Int, isBought: Boolean)

    @Query(
        """
        UPDATE ingredients
        SET listId = :destinationListId
        WHERE id = :id AND listId = :sourceListId AND listId != :destinationListId
        """,
    )
    suspend fun moveIngredient(id: Int, sourceListId: Int, destinationListId: Int): Int

    @Query("DELETE FROM ingredients WHERE listId = :listId AND isBought = 1")
    suspend fun clearBoughtIngredients(listId: Int)

    @Query("SELECT * FROM ingredients WHERE listId = :listId AND isBought = 0 ORDER BY id ASC")
    suspend fun getUnboughtIngredients(listId: Int): List<Ingredient>

    @Query("SELECT * FROM ingredients WHERE listId = :listId AND isBought = 1 ORDER BY id ASC")
    suspend fun getBoughtIngredients(listId: Int): List<Ingredient>
}
