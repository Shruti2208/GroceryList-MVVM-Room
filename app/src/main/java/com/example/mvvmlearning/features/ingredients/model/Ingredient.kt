package com.example.mvvmlearning.features.ingredients.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** A grocery row that belongs to an existing shopping list via [listId]. */
@Entity(
    tableName = "ingredients",
    foreignKeys = [
        ForeignKey(
            entity = ShoppingList::class,
            parentColumns = ["id"],
            childColumns = ["listId"],
        ),
    ],
    // Reads and bulk deletes use listId to find the rows for the open list.
    indices = [Index(value = ["listId"])],
)
data class Ingredient(
    val name: String,
    val listId: Int,
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(defaultValue = "0")
    val isBought: Boolean = false,
)
