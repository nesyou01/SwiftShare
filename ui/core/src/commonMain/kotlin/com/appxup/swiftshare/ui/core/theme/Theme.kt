package com.appxup.swiftshare.ui.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
)


val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF007AFF),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF00468F),
    onPrimaryContainer = Color(0xFFD3E4FF),

    secondary = Color(0xFFC4C6CE),
    onSecondary = Color(0xFF121212),
    secondaryContainer = Color(0xFF2A2D34),
    onSecondaryContainer = Color(0xFFE2E2E6),

    tertiary = Color(0xFF00F2EA),
    onTertiary = Color(0xFF00382F),
    tertiaryContainer = Color(0xFF00504A),
    onTertiaryContainer = Color(0xFF6FFFF3),

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),

    background = Color(0xFF081425),
    onBackground = Color(0xFFE3E2E6),

    surface = Color(0xFF081425),
    onSurface = Color(0xFFE3E2E6),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFFC3C6CF),

    surfaceContainer = Color(0xFF181B22),
    surfaceContainerHigh = Color(0xFF20242C),
    surfaceContainerHighest = Color(0xFF2A2E37),
    surfaceContainerLow = Color(0xFF12151B),
    surfaceContainerLowest = Color(0xFF08090C),

    outline = Color(0xFF3A4457),
    outlineVariant = Color(0xFF1E293B),

    inverseSurface = Color(0xFFE3E2E6),
    inverseOnSurface = Color(0xFF1B1B1F),
    inversePrimary = Color(0xFF0064D6),
    scrim = Color(0xFF000000),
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