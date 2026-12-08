package com.example.mvvmlearning.features.ingredients.ui.picker

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.ui.theme.GroceryGold

@Composable
internal fun ShoppingListsBackground(modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    Canvas(modifier) {
        val width = size.width
        val height = size.height
        drawPath(
            path = Path().apply {
                moveTo(width * .54f, height)
                cubicTo(width * .76f, height * .89f, width * .93f, height * .86f, width, height * .86f)
                lineTo(width, height)
                close()
            },
            color = colors.secondaryContainer,
        )
        drawPath(
            path = Path().apply {
                moveTo(width * .79f, height)
                quadraticTo(width * .91f, height * .91f, width, height * .9f)
                lineTo(width, height)
                close()
            },
            color = colors.primary,
        )
    }
}

@Composable
internal fun ShoppingListsHero() {
    val colors = MaterialTheme.colorScheme
    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth().heightIn(min = 168.dp).clipToBounds(),
    ) {
        if (maxWidth >= 315.dp && LocalDensity.current.fontScale <= 1.3f) {
            Image(
                painter = painterResource(R.drawable.hero_grocery_bag),
                contentDescription = null,
                modifier = Modifier.align(Alignment.TopEnd)
                    .padding(end = 19.dp, top = 5.dp)
                    .size(width = (maxWidth * .38f).coerceAtMost(175.dp), height = 150.dp),
            )
            Canvas(Modifier.matchParentSize()) {
                val width = size.width
                val height = size.height
                drawPath(
                    path = Path().apply {
                        moveTo(width, height * .55f)
                        cubicTo(width * .89f, height * .59f, width * .85f, height * .73f, width * .68f, height * .78f)
                        cubicTo(width * .52f, height * .84f, width * .56f, height, width * .71f, height * .97f)
                        lineTo(width, height * .89f)
                        close()
                    },
                    brush = Brush.horizontalGradient(listOf(colors.secondary, colors.primary)),
                )
                val rays = Path().apply {
                    val x = width * .66f
                    val y = height * .23f
                    moveTo(x, y)
                    relativeLineTo(-12.dp.toPx(), -5.dp.toPx())
                    moveTo(x + 9.dp.toPx(), y - 8.dp.toPx())
                    relativeLineTo(-6.dp.toPx(), -12.dp.toPx())
                    moveTo(x + 20.dp.toPx(), y - 8.dp.toPx())
                    relativeLineTo(1.dp.toPx(), -12.dp.toPx())
                }
                drawPath(rays, color = GroceryGold, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
            }
        }
        Column(
            modifier = Modifier.padding(start = 22.dp, top = 24.dp, bottom = 22.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(stringResource(R.string.picker_title), style = MaterialTheme.typography.displayMedium)
            Canvas(Modifier.size(width = 91.dp, height = 7.dp)) {
                drawPath(
                    path = Path().apply {
                        moveTo(2.dp.toPx(), size.height * .76f)
                        quadraticTo(size.width * .53f, 0f, size.width - 2.dp.toPx(), size.height * .42f)
                    },
                    color = colors.primary,
                    style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round),
                )
            }
        }
    }
}
