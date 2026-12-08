package com.example.mvvmlearning.features.ingredients.ui.picker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.ui.ShoppingListsUiState
import com.example.mvvmlearning.features.ingredients.ui.components.GroceryActionButton

/** Displays saved lists and sends create, open, and retry events to the destination. */
@Composable
internal fun ShoppingListsScreen(
    state: ShoppingListsUiState,
    onNameChanged: (String) -> Unit,
    onCreateList: () -> Unit,
    onOpenList: (Int) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val canCreate = !state.isLoading && !state.isSaving && !state.loadFailed
    var showCreateDialog by rememberSaveable { mutableStateOf(false) }
    var listCountAtOpen by rememberSaveable { mutableIntStateOf(0) }

    // Keep the form open for validation and close it when the ViewModel publishes the saved list.
    LaunchedEffect(state.lists.size) {
        if (showCreateDialog && state.lists.size > listCountAtOpen) {
            showCreateDialog = false
        }
    }

    if (showCreateDialog) {
        NewShoppingListDialog(
            state = state,
            onNameChanged = onNameChanged,
            onCreateList = onCreateList,
            onDismiss = {
                onNameChanged("")
                showCreateDialog = false
            },
            canSubmit = canCreate,
        )
    }

    Box(modifier = modifier.fillMaxSize().background(colors.background)) {
        ShoppingListsBackground(Modifier.matchParentSize())

        Column(Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 6.dp, bottom = 16.dp),
            ) {
                item { ShoppingListsHero() }
                item {
                    Text(
                        text = stringResource(R.string.shopping_lists),
                        style = MaterialTheme.typography.headlineSmall,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier.padding(start = 22.dp, end = 22.dp, bottom = 8.dp),
                    )
                }
                if (state.isLoading) {
                    item {
                        LinearProgressIndicator(Modifier.fillMaxWidth().padding(horizontal = 22.dp))
                    }
                }
                if (state.loadFailed) {
                    item {
                        Column(Modifier.padding(horizontal = 22.dp)) {
                            Text(stringResource(R.string.lists_load_failed), color = colors.error)
                            TextButton(onClick = onRetry) { Text(stringResource(R.string.retry)) }
                        }
                    }
                }
                itemsIndexed(state.lists, key = { _, list -> list.id }) { index, list ->
                    ShoppingListRow(
                        name = list.name,
                        index = index,
                        onClick = { onOpenList(list.id) },
                        modifier = Modifier.padding(horizontal = 22.dp),
                    )
                }
            }
            GroceryActionButton(
                text = stringResource(R.string.new_list),
                onClick = {
                    listCountAtOpen = state.lists.size
                    showCreateDialog = true
                },
                enabled = canCreate,
                modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 24.dp),
            )
        }
    }
}
