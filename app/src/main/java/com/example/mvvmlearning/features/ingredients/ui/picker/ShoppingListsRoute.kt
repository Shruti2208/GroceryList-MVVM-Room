package com.example.mvvmlearning.features.ingredients.ui.picker

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvmlearning.features.ingredients.ui.ShoppingListsViewModel

/** Connects the picker to the ViewModel owned by its navigation entry. */
@Composable
internal fun ShoppingListsRoute(onOpenList: (Int) -> Unit) {
    val viewModel: ShoppingListsViewModel = hiltViewModel()
    ShoppingListsScreen(
        state = viewModel.uiState,
        onNameChanged = viewModel::onNameChanged,
        onCreateList = viewModel::createList,
        onOpenList = onOpenList,
        onRetry = viewModel::loadLists,
    )
}
