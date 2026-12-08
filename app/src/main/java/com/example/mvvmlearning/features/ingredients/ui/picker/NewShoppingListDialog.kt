package com.example.mvvmlearning.features.ingredients.ui.picker

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.ui.ShoppingListsUiState
import com.example.mvvmlearning.features.ingredients.ui.components.GroceryNameDialog

@Composable
internal fun NewShoppingListDialog(
    state: ShoppingListsUiState,
    onNameChanged: (String) -> Unit,
    onCreateList: () -> Unit,
    onDismiss: () -> Unit,
    canSubmit: Boolean,
) {
    GroceryNameDialog(
        title = stringResource(R.string.new_list),
        label = stringResource(R.string.list_name),
        value = state.draft,
        onValueChange = onNameChanged,
        confirmLabel = stringResource(R.string.create_list),
        onConfirm = onCreateList,
        onDismiss = onDismiss,
        canSubmit = canSubmit,
        isSaving = state.isSaving,
        error = state.nameError?.let { stringResource(it) },
    )
}
