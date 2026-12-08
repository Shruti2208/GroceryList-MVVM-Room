package com.example.mvvmlearning.features.ingredients.ui.picker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.ui.theme.GroceryGold

@Composable
internal fun ShoppingListRow(name: String, index: Int, onClick: () -> Unit, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    val isFirst = index == 0
    val icon = when (index) {
        0 -> R.drawable.ic_cart
        1 -> R.drawable.ic_party
        else -> R.drawable.ic_basket
    }
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = if (isFirst) colors.primaryContainer else colors.surfaceContainerLow,
        contentColor = if (isFirst) colors.onPrimaryContainer else colors.onSurface,
        border = if (isFirst) null else BorderStroke(1.dp, colors.outlineVariant),
    ) {
        Box {
            if (isFirst) {
                Canvas(Modifier.matchParentSize()) {
                    drawRect(color = colors.primary, size = size.copy(width = 6.dp.toPx()))
                }
            }
            Row(
                modifier = Modifier.heightIn(min = 70.dp).padding(horizontal = 17.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier.size(42.dp),
                    shape = RoundedCornerShape(13.dp),
                    color = when {
                        isFirst -> colors.primary.copy(alpha = .20f)
                        index % 2 == 1 -> GroceryGold
                        else -> colors.primaryContainer
                    },
                    contentColor = colors.onPrimaryContainer,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(painterResource(icon), contentDescription = null)
                    }
                }
                Text(
                    text = name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleLarge,
                )
                Icon(painterResource(R.drawable.ic_chevron), contentDescription = null)
            }
        }
    }
}
