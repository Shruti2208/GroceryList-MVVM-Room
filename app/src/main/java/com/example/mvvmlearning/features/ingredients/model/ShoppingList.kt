package com.example.mvvmlearning.features.ingredients.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_lists")
data class ShoppingList(
    val name: String,
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
) {
    companion object {
        const val DEFAULT_ID = 1
    }
}
