package com.example.myproject2026.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = DeepGreen,
    onPrimary = Color.White,
    secondary = Terracotta,
    background = Cream,
    surface = Color.White,
    onBackground = Charcoal,
    onSurface = Charcoal
)

private val DarkColors = darkColorScheme(
    primary = Terracotta,
    onPrimary = Color.Black,
    secondary = Cream,
    background = Color(0xFF14110E),
    surface = Color(0xFF1E1A16),
    onBackground = Cream,
    onSurface = Cream
)

@Composable
fun RestaurantTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}