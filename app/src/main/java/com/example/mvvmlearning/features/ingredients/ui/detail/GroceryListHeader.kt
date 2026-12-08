package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.ui.theme.GroceryGold

@Composable
internal fun GroceryListBackButton(onBack: () -> Unit) {
    TextButton(onClick = onBack, modifier = Modifier.padding(start = 6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = null)
            Text(
                text = stringResource(R.string.all_lists),
                modifier = Modifier.padding(start = 8.dp),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Composable
internal fun GroceryListHero(listName: String) {
    BoxWithConstraints(Modifier.fillMaxWidth().heightIn(min = 76.dp).clipToBounds()) {
        val showArtwork = maxWidth >= 260.dp && LocalDensity.current.fontScale <= 1.5f
        val artWidth = if (showArtwork) (maxWidth * .33f).coerceAtMost(148.dp) else 0.dp
        if (showArtwork) {
            Canvas(Modifier.matchParentSize()) {
                drawCircle(
                    color = GroceryGold,
                    radius = size.height * .68f,
                    center = Offset(size.width * .97f, size.height * .78f),
                )
            }
            Image(
                painter = painterResource(R.drawable.hero_tomatoes),
                contentDescription = null,
                modifier = Modifier.align(Alignment.CenterEnd).size(width = artWidth, height = 83.dp),
            )
        }
        Text(
            text = listName,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.align(Alignment.CenterStart).padding(start = 3.dp, end = artWidth),
        )
    }
}
