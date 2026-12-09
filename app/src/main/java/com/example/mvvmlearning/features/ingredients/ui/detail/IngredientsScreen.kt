package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.model.Ingredient
import com.example.mvvmlearning.features.ingredients.model.IngredientFilter
import com.example.mvvmlearning.features.ingredients.ui.IngredientsUiState
import com.example.mvvmlearning.features.ingredients.ui.MoveIngredientUiState

/** Renders grocery UI state and forwards user actions through callbacks. */
@Composable
internal fun IngredientsScreen(
    listName: String,
    state: IngredientsUiState,
    onAdd: (String) -> Unit,
    onDelete: (Int) -> Unit,
    moveIngredientState: MoveIngredientUiState?,
    onOpenMovePicker: (Ingredient) -> Unit,
    onDismissMovePicker: () -> Unit,
    onMoveIngredient: (Int) -> Unit,
    modifier: Modifier = Modifier,
    onBoughtChanged: (Int, Boolean) -> Unit,
    onClearBought: () -> Unit,
    onSearchTextChanged: (String) -> Unit,
    onFilterChanged: (IngredientFilter) -> Unit,
    onSortChanged: (Boolean) -> Unit,
) {
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme
    val keyboardVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0

    if (showAddDialog) {
        AddIngredientDialog(
            onAdd = onAdd,
            onDismiss = { showAddDialog = false },
        )
    }
    if (moveIngredientState != null) {
        MoveIngredientDialog(
            state = moveIngredientState,
            onDismiss = onDismissMovePicker,
            onMove = onMoveIngredient,
        )
    }

    Column(modifier.fillMaxSize().background(colors.background).imePadding()) {
        // The content scrolls under fixed actions. During search the keyboard gets that footer space.
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(start = 17.dp, end = 17.dp, bottom = 14.dp),
        ) {
            item { GroceryListHero(listName) }
            if (!state.isLoading && !state.loadFailed) {
                item {
                    GroceryProgress(
                        boughtCount = state.boughtCount,
                        totalCount = state.totalCount,
                        modifier = Modifier.padding(top = 5.dp, bottom = 10.dp),
                    )
                }
            }
            item {
                GrocerySearchAndFilters(
                    searchText = state.searchText,
                    selectedFilter = state.selectedFilter,
                    sortAlphabetically = state.sortAlphabetically,
                    searchEnabled = !state.isLoading && !state.loadFailed,
                    onSearchTextChanged = onSearchTextChanged,
                    onFilterChanged = onFilterChanged,
                    onSortChanged = onSortChanged,
                )
            }

            when {
                state.isLoading -> item {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp))
                }
                state.loadFailed -> item {
                    Text(
                        text = stringResource(R.string.groceries_load_failed),
                        color = colors.error,
                        modifier = Modifier.padding(vertical = 14.dp),
                    )
                }
                state.visibleItems.isEmpty() -> item { GroceryListEmptyState(state) }
            }

            // Stable keys keep each row's overflow menu with its grocery as search results change.
            itemsIndexed(state.visibleItems, key = { _, ingredient -> ingredient.id }) { index, ingredient ->
                GroceryRow(
                    ingredient = ingredient,
                    isFirst = index == 0,
                    isLast = index == state.visibleItems.lastIndex,
                    onBoughtChanged = { checked -> onBoughtChanged(ingredient.id, checked) },
                    onOpenMovePicker = { onOpenMovePicker(ingredient) },
                    onDelete = { onDelete(ingredient.id) },
                )
            }
        }

        if (!keyboardVisible) {
            GroceryListFooter(
                hasBoughtItems = state.hasBoughtItems,
                onClearBought = onClearBought,
                onAddItem = { showAddDialog = true },
            )
        }
    }
}
