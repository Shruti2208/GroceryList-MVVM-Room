package com.example.mvvmlearning.features.ingredients.model

/** The three row filters the grocery ViewModel can apply to the current list. */
enum class IngredientFilter(val label: String) {
    ALL("All"),
    TO_BUY("To buy"),
    BOUGHT("Bought"),
}
