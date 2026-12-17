package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = NaturalPrimary,
    onPrimary = Color.White,
    primaryContainer = NaturalContainer,
    onPrimaryContainer = NaturalPrimaryDark,
    secondary = NaturalPrimarySoft,
    onSecondary = Color.White,
    secondaryContainer = NaturalPillActive,
    onSecondaryContainer = NaturalPrimaryDark,
    tertiary = NaturalAccentWarm,
    onTertiary = Color.White,
    tertiaryContainer = NaturalHighlight,
    onTertiaryContainer = NaturalPrimaryDark,
    background = NaturalBg,
    onBackground = NaturalTextPrimary,
    surface = NaturalSurface,
    onSurface = NaturalTextPrimary,
    surfaceVariant = NaturalSurfaceVariant,
    onSurfaceVariant = NaturalTextSecondary,
    outline = NaturalBorder,
    outlineVariant = NaturalBorderLight,
    error = NaturalAccentWarm,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = NaturalDarkPrimary,
    onPrimary = Color(0xFF0F2012),
    primaryContainer = NaturalDarkSurfaceVariant,
    onPrimaryContainer = NaturalDarkTextPrimary,
    secondary = Color(0xFF98CCA2),
    onSecondary = Color(0xFF102816),
    secondaryContainer = NaturalDarkSurfaceVariant,
    onSecondaryContainer = NaturalDarkTextPrimary,
    tertiary = Color(0xFFE5A192),
    onTertiary = Color(0xFF441810),
    tertiaryContainer = Color(0xFF5D271D),
    onTertiaryContainer = Color(0xFFFFDAD4),
    background = NaturalDarkBg,
    onBackground = NaturalDarkTextPrimary,
    surface = NaturalDarkSurface,
    onSurface = NaturalDarkTextPrimary,
    surfaceVariant = NaturalDarkSurfaceVariant,
    onSurfaceVariant = NaturalDarkTextSecondary,
    outline = NaturalDarkBorder,
    outlineVariant = Color(0xFF2C352B),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

@Composable
fun MyApplicationTheme(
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
