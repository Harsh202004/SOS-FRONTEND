package com.smartsos.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Forest,
    secondary = Clay,
    tertiary = Charcoal,
    background = Sand,
    surface = ColorWhite,
    onPrimary = ColorWhite,
    onSecondary = ColorWhite,
    onBackground = Charcoal,
    onSurface = Charcoal,
    onSurfaceVariant = Forest,
    error = AlertRed
)

private val DarkColors = darkColorScheme(
    primary = Mist,
    secondary = Clay,
    tertiary = Sand,
    background = Charcoal,
    surface = Forest,
    onPrimary = Charcoal,
    onSecondary = ColorWhite,
    onBackground = Sand,
    onSurface = Sand,
    onSurfaceVariant = Mist,
    error = AlertRed
)

@Composable
fun SmartSosTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = SmartSosTypography,
        content = content
    )
}
