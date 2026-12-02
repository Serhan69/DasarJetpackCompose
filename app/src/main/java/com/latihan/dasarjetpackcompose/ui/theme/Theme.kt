package com.latihan.dasarjetpackcompose.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Navy900,
    onPrimary = Color.White,
    primaryContainer = Navy800,
    onPrimaryContainer = Color.White,
    secondary = CyanDark,
    onSecondary = Color.White,
    secondaryContainer = CyanContainer,
    onSecondaryContainer = Navy900,
    tertiary = CyanPrimary,
    background = BackgroundLight,
    onBackground = TextDark,
    surface = SurfaceLight,
    onSurface = TextDark,
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Navy700
)

private val DarkColorScheme = darkColorScheme(
    primary = CyanLight,
    onPrimary = Navy900,
    primaryContainer = Navy900,
    onPrimaryContainer = Color.White,
    secondary = CyanPrimary,
    onSecondary = Navy900,
    secondaryContainer = Navy800,
    onSecondaryContainer = CyanLight,
    tertiary = CyanLight,
    background = Navy900,
    onBackground = TextLight,
    surface = Navy800,
    onSurface = TextLight,
    surfaceVariant = Navy700,
    onSurfaceVariant = Color(0xFFCBD5E1)
)

@Composable
fun DasarJetpackComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
