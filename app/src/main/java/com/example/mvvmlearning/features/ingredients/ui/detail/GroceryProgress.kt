package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R

@Composable
internal fun GroceryProgress(boughtCount: Int, totalCount: Int, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val steps = totalCount.coerceAtMost(5)
    // Short lists get one check per item. Longer lists use the five marks as a summary.
    val checkedSteps = if (totalCount == 0) 0L else boughtCount.toLong() * steps / totalCount
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(17.dp),
        color = colors.primaryContainer,
        contentColor = colors.onPrimaryContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = pluralStringResource(
                    R.plurals.grocery_progress,
                    boughtCount,
                    boughtCount,
                    totalCount,
                ),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge,
            )
            repeat(steps) { step ->
                val checked = step < checkedSteps
                Surface(
                    modifier = Modifier.size(22.dp),
                    shape = RoundedCornerShape(5.dp),
                    color = if (checked) colors.primary else colors.primaryContainer,
                    contentColor = colors.onPrimary,
                    border = if (checked) null else BorderStroke(1.dp, colors.outline),
                ) {
                    if (checked) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painterResource(R.drawable.ic_check),
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
