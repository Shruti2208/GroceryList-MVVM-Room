package com.example.mvvmlearning.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Material color roles give corresponding surfaces and content colors to screens in both themes.
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF245C45),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD8EBDE),
    onPrimaryContainer = Color(0xFF163C2B),
    secondary = Color(0xFF5A6847),
    secondaryContainer = Color(0xFFE9EDDB),
    onSecondaryContainer = Color(0xFF354127),
    background = Color(0xFFF8F7F2),
    onBackground = Color(0xFF202D25),
    surface = Color(0xFFF8F7F2),
    onSurface = Color(0xFF202D25),
    surfaceContainerLow = Color(0xFFFFFFFF),
    onSurfaceVariant = Color(0xFF606B61),
    outline = Color(0xFF7B887B),
    outlineVariant = Color(0xFFDFE5DC),
    error = Color(0xFFA13E36),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFA2D4B4),
    onPrimary = Color(0xFF123825),
    primaryContainer = Color(0xFF245C45),
    onPrimaryContainer = Color(0xFFD8EBDE),
    secondary = Color(0xFFC2CDAA),
    secondaryContainer = Color(0xFF354127),
    onSecondaryContainer = Color(0xFFE9EDDB),
    background = Color(0xFF141C17),
    onBackground = Color(0xFFE2E9DF),
    surface = Color(0xFF141C17),
    onSurface = Color(0xFFE2E9DF),
    surfaceContainerLow = Color(0xFF1D2921),
    onSurfaceVariant = Color(0xFFB8C6BA),
    outline = Color(0xFF8B9C8E),
    outlineVariant = Color(0xFF3B4D40),
    error = Color(0xFFFFB4AB),
)

/** Applies the shared Material theme to all destinations and follows the system theme by default. */
@Composable
fun MVVMLearningTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content,
    )
}
