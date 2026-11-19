package com.example.mvvmlearning.features.ingredients.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.mvvmlearning.features.ingredients.model.Ingredient

@Dao
interface IngredientDao {
    @Insert
    suspend fun insertIngredient(ingredient: Ingredient)

    @Query("SELECT * FROM ingredients ORDER BY id ASC")
    suspend fun getIngredients(): List<Ingredient>

    @Query("DELETE FROM ingredients WHERE id = :id")
    suspend fun deleteIngredient(id: Int)

    @Query("UPDATE ingredients SET isBought = :isBought WHERE id = :id")
    suspend fun setBought(id: Int, isBought: Boolean)

    @Query("DELETE FROM ingredients WHERE isBought = 1")
    suspend fun clearBoughtIngredients()

    @Query("SELECT * FROM ingredients WHERE isBought = 0 ORDER BY id ASC")
    suspend fun getUnboughtIngredients(): List<Ingredient>

    @Query("SELECT * FROM ingredients WHERE isBought = 1 ORDER BY id ASC")
    suspend fun getBoughtIngredients(): List<Ingredient>
}