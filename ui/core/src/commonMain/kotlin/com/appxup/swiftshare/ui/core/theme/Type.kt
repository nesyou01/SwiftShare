package com.appxup.swiftshare.ui.core.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


private val MontserratFontFamily
    @Composable
    get() =
        FontFamily(

        )

val Typography: Typography
    @Composable
    get() {
        val fontFamily = MontserratFontFamily

        return Typography().run {
            copy(
                displayLarge = displayLarge.copy(
                    fontFamily = fontFamily
                ),
                displayMedium = displayMedium.copy(
                    fontFamily = fontFamily
                ),
                displaySmall = displaySmall.copy(
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Bold
                ),
                headlineLarge = headlineLarge.copy(
                    fontFamily = fontFamily
                ),
                headlineMedium = headlineMedium.copy(
                    fontFamily = fontFamily
                ),
                headlineSmall = headlineSmall.copy(
                    fontFamily = fontFamily
                ),
                titleLarge = titleLarge.copy(
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.SemiBold
                ),
                titleMedium = titleMedium.copy(
                    fontFamily = fontFamily
                ),
                titleSmall = titleSmall.copy(
                    fontFamily = fontFamily
                ),
                bodyLarge = bodyLarge.copy(
                    fontFamily = fontFamily
                ),
                bodyMedium = bodyMedium.copy(
                    fontFamily = fontFamily
                ),
                bodySmall = bodySmall.copy(
                    fontFamily = fontFamily
                ),
                labelLarge = labelLarge.copy(
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.0.sp
                ),
                labelMedium = labelMedium.copy(
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.0.sp
                ),
                labelSmall = labelSmall.copy(
                    fontFamily = fontFamily,
                    fontSize = 12.0.sp
                )
            )
        }
    }