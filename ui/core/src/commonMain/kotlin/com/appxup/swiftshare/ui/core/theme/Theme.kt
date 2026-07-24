package com.appxup.swiftshare.ui.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFF0050),
    primaryContainer = Color(0xFF230C20),
    onPrimary = Color.White,

    secondary = Color(0xFF00EEFC),
    onSecondary = Color(0xFF0A0E1A),
    secondaryContainer = Color(0xFF1A1F2F),

    tertiary = Color(0xFFFF8B9B),
    onTertiary = Color(0xFF63001F),

    background = Color(0xFF0A0E1A),
    onBackground = Color.White,

    surface = Color(0xFF0A0E1A),

    onSecondaryFixed = Color(0xFFA7AABB),

    tertiaryFixed = Color(0xFF00C47D),
    onTertiaryFixed = Color.White,

    error = Color(0xFFFF716C),

    outlineVariant = Color(0xFF1E2744),

    surfaceVariant = Color(0xFF0E1320),
    onSurfaceVariant = Color(0xFFA8ABBC),


    surfaceContainerLow = Color(0xFF131826),

    surfaceBright = Color(0xFF1D1034),

    inverseOnSurface = Color(0xFF0A0E1A),

    outline = Color(0xFF1B3277),

    onPrimaryFixedVariant = Color(0xFF9CB4D7),

    onSurface = Color.White,

    surfaceContainer = Color(0xFF0A0E1A),
)


@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    val isDark = true
    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme


    CompositionLocalProvider {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}