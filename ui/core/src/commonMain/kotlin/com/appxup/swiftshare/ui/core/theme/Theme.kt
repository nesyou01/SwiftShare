package com.appxup.swiftshare.ui.core.theme

import androidx.compose.material3.ExperimentalMaterial3ComponentOverrideApi
import androidx.compose.material3.LocalNavigationBarOverride
import androidx.compose.material3.LocalSingleRowTopAppBarOverride
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.appxup.swiftshare.ui.core.components.DefaultNavigationBarOverride
import com.appxup.swiftshare.ui.core.components.DefaultSingleRowTopAppBarOverride

private val LightColorScheme = lightColorScheme(
)


val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF007AFF),
    onPrimary = Color(0xFF00285C),
    primaryContainer = Color(0xFF152C51),
    onPrimaryContainer = Color(0xFFADC6FF),
    primaryFixed = Color.White,

    secondary = Color(0xFFC4C6CE),
    onSecondary = Color(0xFF121212),
    secondaryContainer = Color(0xFF2A2D34),
    onSecondaryContainer = Color(0xFFE2E2E6),

    tertiary = Color(0xFF00F2EA),
    onTertiary = Color(0xFF003735),
    tertiaryContainer = Color(0xFF215663),
    onTertiaryContainer = Color(0xFF00F2EA),

    error = Color(0xFF93000A),
    onError = Color(0xFFFFB4AB),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),

    background = Color(0xFF081425),
    onBackground = Color(0xFFE3E2E6),

    surface = Color(0xFF081425),
    onSurface = Color(0xFFE3E2E6),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFFC1C6D7),

    surfaceContainer = Color(0xFF181B22),
    surfaceContainerHigh = Color(0xFF20242C),
    surfaceContainerHighest = Color(0xFF152132),
    surfaceContainerLow = Color(0xFF12151B),
    surfaceContainerLowest = Color(0xFF08090C),


    surfaceTint = Color(0xFF2A3548),

    surfaceBright = Color(0xFF101B2D),

    surfaceDim = Color(0xFFADC6FF),

    outline = Color(0xFF47515F),
    outlineVariant = Color(0xFF212C3B),

    inverseSurface = Color(0xFFE3E2E6),
    inverseOnSurface = Color(0xFF081425),
    inversePrimary = Color(0xFF0064D6),
    scrim = Color(0xFF000000),
)

val PRIMARY_BRUSH = Brush.linearGradient(
    listOf(
        Color(0xFF4B8EFF),
        Color(0xFF005BC1)
    )
)

val PREMIUM_BRUSH = Brush.linearGradient(
    listOf(
        Color(0xFF2A3548),
        Color(0xFF1F2A3C)
    )
)


@OptIn(ExperimentalMaterial3ComponentOverrideApi::class)
@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    val isDark = true
    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(
        LocalNavigationBarOverride provides DefaultNavigationBarOverride,
        LocalSingleRowTopAppBarOverride provides DefaultSingleRowTopAppBarOverride
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}