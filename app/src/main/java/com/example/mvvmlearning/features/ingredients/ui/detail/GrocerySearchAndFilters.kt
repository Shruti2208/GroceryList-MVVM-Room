package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.model.IngredientFilter

@Composable
internal fun GrocerySearchAndFilters(
    searchText: String,
    selectedFilter: IngredientFilter,
    sortAlphabetically: Boolean,
    searchEnabled: Boolean,
    onSearchTextChanged: (String) -> Unit,
    onFilterChanged: (IngredientFilter) -> Unit,
    onSortChanged: (Boolean) -> Unit,
) {
    Column(
        modifier = Modifier.padding(bottom = 11.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        GrocerySearchField(
            value = searchText,
            enabled = searchEnabled,
            onValueChange = onSearchTextChanged,
        )
        GroceryFilterPills(selectedFilter = selectedFilter, onFilterChanged = onFilterChanged)
        FilterChip(
            selected = sortAlphabetically,
            onClick = { onSortChanged(!sortAlphabetically) },
            label = { Text(stringResource(R.string.sort_alphabetically)) },
        )
    }
}

@Composable
private fun GrocerySearchField(value: String, enabled: Boolean, onValueChange: (String) -> Unit) {
    val focusManager = LocalFocusManager.current
    val searchLabel = stringResource(R.string.search_groceries)
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(searchLabel) },
        leadingIcon = { Icon(painterResource(R.drawable.ic_search), contentDescription = null) },
        singleLine = true,
        enabled = enabled,
        shape = CircleShape,
        modifier = Modifier.fillMaxWidth().semantics { contentDescription = searchLabel },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
    )
}

@Composable
private fun GroceryFilterPills(
    selectedFilter: IngredientFilter,
    onFilterChanged: (IngredientFilter) -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
        IngredientFilter.entries.forEach { filter ->
            val selected = selectedFilter == filter
            Surface(
                selected = selected,
                onClick = { onFilterChanged(filter) },
                modifier = Modifier.weight(1f).heightIn(min = 44.dp),
                shape = CircleShape,
                color = if (selected) colors.primary else colors.secondaryContainer,
                contentColor = if (selected) colors.onPrimary else colors.onSecondaryContainer,
            ) {
                Box(Modifier.padding(horizontal = 6.dp, vertical = 8.dp), contentAlignment = Alignment.Center) {
                    Text(filter.label, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
                }
            }
        }
    }
}
