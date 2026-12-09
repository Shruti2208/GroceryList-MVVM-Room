package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.ui.IngredientsViewModel

/** Connects the grocery destination's ViewModel to its screen and keeps Back available while loading. */
@Composable
internal fun IngredientsRoute(onBack: () -> Unit) {
    val viewModel: IngredientsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val list = viewModel.shoppingList

    Column(modifier = Modifier.fillMaxSize()) {
        GroceryListBackButton(onBack = onBack)
        if (!viewModel.isLoadingList && list != null) {
            IngredientsScreen(
                listName = list.name,
                state = uiState,
                onAdd = viewModel::addItem,
                onDelete = viewModel::removeItem,
                moveIngredientState = viewModel.moveIngredientState,
                onOpenMovePicker = viewModel::openMovePicker,
                onDismissMovePicker = viewModel::dismissMovePicker,
                onMoveIngredient = viewModel::moveIngredient,
                onBoughtChanged = viewModel::setBought,
                onClearBought = viewModel::clearBought,
                onSearchTextChanged = viewModel::onSearchTextChanged,
                onFilterChanged = viewModel::selectFilter,
                onSortChanged = viewModel::onSortChanged,
            )
        } else {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if (viewModel.isLoadingList) {
                    CircularProgressIndicator()
                } else {
                    Text(stringResource(R.string.list_unavailable))
                }
            }
        }
    }
}
