package com.example.mvvmlearning.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Material color roles give corresponding surfaces and content colors to screens in both themes.
internal val GroceryGold = Color(0xFFFFBF36)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF5018BE),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFECE3FC),
    onPrimaryContainer = Color(0xFF17102B),
    secondary = Color(0xFF230D52),
    secondaryContainer = Color(0xFFEAE3F6),
    onSecondaryContainer = Color(0xFF261B3A),
    background = Color(0xFFF7F5F8),
    onBackground = Color(0xFF13111F),
    surface = Color(0xFFF7F5F8),
    onSurface = Color(0xFF13111F),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFE8E0F0),
    onSurfaceVariant = Color(0xFF625B6D),
    outline = Color(0xFF898095),
    outlineVariant = Color(0xFFD8D0E2),
    error = Color(0xFFBA1425),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7939E7),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE5D6FF),
    onPrimaryContainer = Color(0xFF181027),
    secondary = Color(0xFF6120D4),
    secondaryContainer = Color(0xFF362557),
    onSecondaryContainer = Color(0xFFE9DEFA),
    background = Color(0xFF11111F),
    onBackground = Color(0xFFFAF8FF),
    surface = Color(0xFF161527),
    onSurface = Color(0xFFFAF8FF),
    surfaceContainerLow = Color(0xFF232138),
    surfaceVariant = Color(0xFF343048),
    onSurfaceVariant = Color(0xFFCECADB),
    outline = Color(0xFF8A819C),
    outlineVariant = Color(0xFF3D3655),
    error = Color(0xFFFFA7AA),
)

/** Supplies the dark palette for the list picker and the light palette for grocery details. */
@Composable
fun MVVMLearningTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content,
    )
}
