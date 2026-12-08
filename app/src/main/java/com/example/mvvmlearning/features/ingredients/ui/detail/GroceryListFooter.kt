package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.ui.components.GroceryActionButton

@Composable
internal fun GroceryListFooter(
    hasBoughtItems: Boolean,
    onClearBought: () -> Unit,
    onAddItem: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = Modifier.padding(start = 17.dp, end = 17.dp, top = 6.dp, bottom = 19.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp),
    ) {
        OutlinedButton(
            onClick = onClearBought,
            enabled = hasBoughtItems,
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
            border = BorderStroke(1.dp, if (hasBoughtItems) colors.error else colors.outlineVariant),
        ) {
            Text(
                text = stringResource(R.string.clear_bought_items),
                color = if (hasBoughtItems) colors.error else colors.onSurfaceVariant,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        GroceryActionButton(
            text = stringResource(R.string.add_item),
            onClick = onAddItem,
        )
    }
}
