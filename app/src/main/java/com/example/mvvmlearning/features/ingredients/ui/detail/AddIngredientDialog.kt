package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.ui.components.GroceryNameDialog

@Composable
internal fun AddIngredientDialog(onAdd: (String) -> Unit, onDismiss: () -> Unit) {
    // The draft is tied to this dialog and survives a configuration change while it is open.
    var input by rememberSaveable { mutableStateOf("") }

    GroceryNameDialog(
        title = stringResource(R.string.add_item),
        label = stringResource(R.string.grocery_name),
        value = input,
        onValueChange = { input = it },
        confirmLabel = stringResource(R.string.add_item),
        onConfirm = {
            val name = input.trim()
            if (name.isNotEmpty()) {
                onAdd(name)
                onDismiss()
            }
        },
        onDismiss = onDismiss,
        canSubmit = input.isNotBlank(),
    )
}
