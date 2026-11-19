package com.example.mvvmlearning.features.ingredients.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ingredients")//@Entity tells Room to create a table named ingredients.
data class Ingredient(val name: String,
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(defaultValue = "0")//Room stores a Boolean as 0 for false and 1 for true.
    val isBought: Boolean = false,) {

}
