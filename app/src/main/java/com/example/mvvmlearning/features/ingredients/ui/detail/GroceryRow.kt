package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.model.Ingredient

@Composable
internal fun GroceryRow(
    ingredient: Ingredient,
    isFirst: Boolean,
    isLast: Boolean,
    onBoughtChanged: (Boolean) -> Unit,
    onOpenMovePicker: () -> Unit,
    onDelete: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    var actionsExpanded by remember { mutableStateOf(false) }
    val topCorner = if (isFirst) 17.dp else 0.dp
    val bottomCorner = if (isLast) 17.dp else 0.dp
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topCorner, topCorner, bottomCorner, bottomCorner),
        color = colors.surfaceContainerLow,
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(checked = ingredient.isBought, onCheckedChange = onBoughtChanged)
                Text(
                    text = ingredient.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (ingredient.isBought) colors.onSurfaceVariant else colors.onSurface,
                    textDecoration = if (ingredient.isBought) TextDecoration.LineThrough else TextDecoration.None,
                )
                Box {
                    IconButton(onClick = { actionsExpanded = true }) {
                        Icon(
                            painterResource(R.drawable.ic_more_vert),
                            contentDescription = stringResource(R.string.grocery_actions, ingredient.name),
                            modifier = Modifier.rotate(90f),
                        )
                    }
                    DropdownMenu(expanded = actionsExpanded, onDismissRequest = { actionsExpanded = false }) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.move_to)) },
                            onClick = {
                                actionsExpanded = false
                                onOpenMovePicker()
                            },
                        )
                    }
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        painterResource(R.drawable.ic_delete),
                        contentDescription = stringResource(R.string.delete_grocery, ingredient.name),
                        tint = colors.error,
                    )
                }
            }
            if (!isLast) {
                HorizontalDivider(modifier = Modifier.padding(horizontal = 12.dp), color = colors.outlineVariant)
            }
        }
    }
}
