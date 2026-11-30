package com.target.targetcasestudy.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TargetRed = Color(0xFFCC0000)
private val TargetRedDark = Color(0xFFAA0000)
private val TargetGreen = Color(0xFF008300)
private val TargetGreenLight = Color(0xFF4CAF50)

private val LightColorScheme = lightColorScheme(
    primary = TargetRed,
    onPrimary = Color.White,
    primaryContainer = TargetRedDark,
    onPrimaryContainer = Color.White,
    secondary = TargetGreen,
    onSecondary = Color.White,
    surface = Color.White,
    onSurface = Color.Black,
    onSurfaceVariant = Color(0xFF666666),
    outlineVariant = Color(0xFFDDDDDD)
)

private val DarkColorScheme = darkColorScheme(
    primary = TargetRed,
    onPrimary = Color.White,
    primaryContainer = TargetRedDark,
    onPrimaryContainer = Color.White,
    secondary = TargetGreenLight,
    onSecondary = Color.Black,
    surface = Color(0xFF1C1C1C),
    onSurface = Color.White,
    onSurfaceVariant = Color(0xFFAAAAAA),
    outlineVariant = Color(0xFF444444)
)

@Composable
fun TargetTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        content = content
    )
}