package com.example.mvvmlearning.features.ingredients.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/** A named list whose Room-generated ID is shared by its groceries and its navigation route. */
@Entity(tableName = "shopping_lists")
data class ShoppingList(
    val name: String,
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
) {
    companion object {
        // Fresh installs and the migration seed My Groceries with this same ID.
        const val DEFAULT_ID = 1
    }
}
