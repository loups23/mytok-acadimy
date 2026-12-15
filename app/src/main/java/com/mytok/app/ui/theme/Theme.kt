package com.mytok.app.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF00fff5),
    onPrimary = Color(0xFF08080c),
    secondary = Color(0xFFff00ff),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF9d00ff),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFF08080c),
    onBackground = Color(0xFFf0f4ff),
    surface = Color(0xFF0c0c16),
    onSurface = Color(0xFFf0f4ff),
    error = Color(0xFFFF5252),
    onError = Color(0xFFFFFFFF)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}