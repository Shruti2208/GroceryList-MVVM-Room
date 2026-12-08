package com.example.mvvmlearning.features.ingredients.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.model.IngredientFilter
import com.example.mvvmlearning.features.ingredients.model.Ingredient

/** Renders grocery UI state and forwards user actions through callbacks. */
@Composable
fun IngredientsScreen(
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
) {
    // The add-item draft is local to this screen. The ViewModel holds search text because it drives filtering.
    var input by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    fun addIngredient() {
        val name = input.trim()
        if (name.isNotEmpty()) {
            onAdd(name)
            input = ""
        }
    }

    if (moveIngredientState != null) {
        MoveIngredientDialog(
            state = moveIngredientState,
            onDismiss = onDismissMovePicker,
            onMove = onMoveIngredient,
        )
    }

    // Scroll the form, search controls, and results together when the keyboard reduces the available height.
    LazyColumn(
        modifier = modifier.fillMaxSize().imePadding(),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(28.dp),
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = listName,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        label = { Text("What do you need?") },
                        placeholder = { Text("Milk, eggs, apples…") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Sentences,
                            imeAction = ImeAction.Done,
                        ),
                        keyboardActions = KeyboardActions(onDone = { addIngredient() }),
                    )
                    Button(
                        onClick = { addIngredient() },
                        enabled = input.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Text(
                            text = "Add to list",
                            modifier = Modifier.padding(vertical = 6.dp),
                        )
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state.searchText,
                    onValueChange = onSearchTextChanged,
                    label = { Text(stringResource(R.string.search_groceries)) },
                    singleLine = true,
                    enabled = !state.isLoading && !state.loadFailed,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IngredientFilter.entries.forEach { filter ->
                        FilterChip(
                            selected = state.selectedFilter == filter,
                            onClick = { onFilterChanged(filter) },
                            label = { Text(filter.label) },
                            shape = RoundedCornerShape(50),
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (!state.isLoading && !state.loadFailed) {
                        // Both counts describe the whole list, regardless of which rows are visible.
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(
                                text = pluralStringResource(
                                    R.plurals.grocery_progress,
                                    state.boughtCount,
                                    state.boughtCount,
                                    state.totalCount,
                                ),
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            )
                        }
                    }
                    TextButton(
                        onClick = onClearBought,
                        enabled = state.hasBoughtItems,
                    ) {
                        Text("Clear bought items")
                    }
                }
            }
        }

        when {
            state.isLoading -> item {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
            state.loadFailed -> item {
                Text(
                    text = stringResource(R.string.groceries_load_failed),
                    color = MaterialTheme.colorScheme.error,
                )
            }
            state.visibleItems.isEmpty() -> item {
                GroceryListEmptyState(state)
            }
        }

        // Keep menu state attached to the grocery ID as filtering changes row positions.
        items(state.visibleItems, key = { it.id }) { ingredient ->
            var actionsExpanded by remember { mutableStateOf(false) }
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (ingredient.isBought) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceContainerLow
                },
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Checkbox(
                        checked = ingredient.isBought,
                        onCheckedChange = { checked ->
                            onBoughtChanged(ingredient.id, checked)
                        },
                    )
                    Text(
                        text = ingredient.name,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        textDecoration = if (ingredient.isBought) {
                            TextDecoration.LineThrough
                        } else {
                            TextDecoration.None
                        },
                    )
                    Box {
                        IconButton(onClick = { actionsExpanded = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_more_vert),
                                contentDescription = stringResource(
                                    R.string.grocery_actions,
                                    ingredient.name,
                                ),
                            )
                        }
                        DropdownMenu(
                            expanded = actionsExpanded,
                            onDismissRequest = { actionsExpanded = false },
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.move_to)) },
                                onClick = {
                                    actionsExpanded = false
                                    onOpenMovePicker(ingredient)
                                },
                            )
                        }
                    }
                    IconButton(onClick = { onDelete(ingredient.id) }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_delete),
                            contentDescription = stringResource(
                                R.string.delete_grocery,
                                ingredient.name,
                            ),
                            tint = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GroceryListEmptyState(state: IngredientsUiState) {
    // A search with zero results can still have groceries in the underlying list.
    val noSearchMatches = state.searchText.isNotBlank() && state.totalCount > 0
    val (title, description) = when {
        noSearchMatches -> stringResource(R.string.no_matching_groceries) to
            stringResource(R.string.adjust_grocery_search)
        state.selectedFilter == IngredientFilter.TO_BUY -> "Nothing left to buy" to
            "Add an item or choose All to see your list."
        state.selectedFilter == IngredientFilter.BOUGHT -> "No bought items yet" to
            "Check an item to see it here."
        else -> "Your list starts here" to "Add your first grocery item above."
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

@Composable
private fun MoveIngredientDialog(
    state: MoveIngredientUiState,
    onDismiss: () -> Unit,
    onMove: (Int) -> Unit,
) {
    // The ViewModel supplies destinations and tracks the save while the dialog renders that state.
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.move_item_title, state.ingredient.name)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val error = state.error
                if (error != null) {
                    Text(stringResource(error), color = MaterialTheme.colorScheme.error)
                }
                if (state.isLoading || state.isMoving) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
                if (state.destinations.isEmpty() && !state.isLoading && error == null) {
                    Text(stringResource(R.string.move_no_other_lists))
                }
                if (state.destinations.isNotEmpty()) {
                    LazyColumn(modifier = Modifier.heightIn(max = 240.dp)) {
                        items(state.destinations, key = { it.id }) { destination ->
                            Surface(
                                onClick = { onMove(destination.id) },
                                enabled = !state.isMoving,
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                            ) {
                                Text(destination.name, modifier = Modifier.padding(12.dp))
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss, enabled = !state.isMoving) {
                Text(stringResource(android.R.string.cancel))
            }
        },
    )
}
