package com.example.mvvmlearning.features.ingredients.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mvvmlearning.features.ingredients.model.Ingredient
import com.example.mvvmlearning.features.ingredients.model.ShoppingList

/** Room generates this database implementation and its DAOs from the declared schema. */
@Database(
    entities = [Ingredient::class, ShoppingList::class],
    version = 3,
    exportSchema = false,
)
abstract class IngredientsDatabase : RoomDatabase() {
    abstract fun ingredientDao(): IngredientDao
    abstract fun shoppingListDao(): ShoppingListDao
}
