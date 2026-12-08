package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.model.IngredientFilter
import com.example.mvvmlearning.features.ingredients.ui.IngredientsUiState

@Composable
internal fun GroceryListEmptyState(state: IngredientsUiState) {
    // A search with zero results can still have groceries in the underlying list.
    val noSearchMatches = state.searchText.isNotBlank() && state.totalCount > 0
    val (title, description) = when {
        noSearchMatches -> stringResource(R.string.no_matching_groceries) to
            stringResource(R.string.adjust_grocery_search)
        state.selectedFilter == IngredientFilter.TO_BUY -> "Nothing left to buy" to
            "Add an item or choose All to see your list."
        state.selectedFilter == IngredientFilter.BOUGHT -> "No bought items yet" to
            "Check an item to see it here."
        else -> "Your list starts here" to stringResource(R.string.add_first_grocery)
    }
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}
