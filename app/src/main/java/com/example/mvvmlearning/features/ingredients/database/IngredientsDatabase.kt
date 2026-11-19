package com.example.mvvmlearning.features.ingredients.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mvvmlearning.features.ingredients.model.Ingredient

@Database(
    entities = [Ingredient::class],//entities lists the tables in this database. We currently have one.
    version = 2,//is the first version of the database structure.
    exportSchema = false,
)
abstract class IngredientsDatabase : RoomDatabase() {//The class is abstract because Room generates its implementation, including the code that provides your DAO.
    abstract fun ingredientDao(): IngredientDao//gives you access to your insert, read, and delete functions
}