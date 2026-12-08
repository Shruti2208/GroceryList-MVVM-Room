package com.example.mvvmlearning.features.ingredients.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ingredients",
    foreignKeys = [
        ForeignKey(
            entity = ShoppingList::class,
            parentColumns = ["id"],
            childColumns = ["listId"],
        ),
    ],
    indices = [Index(value = ["listId"])],
)
data class Ingredient(
    val name: String,
    val listId: Int,
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(defaultValue = "0")
    val isBought: Boolean = false,
)
