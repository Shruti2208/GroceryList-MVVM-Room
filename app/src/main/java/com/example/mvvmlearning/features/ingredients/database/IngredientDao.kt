package com.example.mvvmlearning.features.ingredients.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.mvvmlearning.features.ingredients.model.Ingredient
import kotlinx.coroutines.flow.Flow

@Dao
interface IngredientDao {
    @Insert
    suspend fun insertIngredient(ingredient: Ingredient)

    // Room reruns this query after changes to the ingredients table. Each result covers one list.
    @Query("SELECT * FROM ingredients WHERE listId = :listId ORDER BY id ASC")
    fun observeIngredients(listId: Int): Flow<List<Ingredient>>

    @Query("DELETE FROM ingredients WHERE listId = :listId AND id = :id")
    suspend fun deleteIngredient(listId: Int, id: Int)

    @Query("UPDATE ingredients SET isBought = :isBought WHERE listId = :listId AND id = :id")
    suspend fun setBought(listId: Int, id: Int, isBought: Boolean)

    // Moving changes the list ID in place, preserving the grocery ID and bought status.
    @Query(
        """
        UPDATE ingredients
        SET listId = :destinationListId
        WHERE id = :id AND listId = :sourceListId AND listId != :destinationListId
        """,
    )
    suspend fun moveIngredient(id: Int, sourceListId: Int, destinationListId: Int): Int

    // Grocery actions are list-scoped, including this bulk delete.
    @Query("DELETE FROM ingredients WHERE listId = :listId AND isBought = 1")
    suspend fun clearBoughtIngredients(listId: Int)
}
