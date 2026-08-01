package com.appxup.swiftshare.ui.core.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import swiftshare.ui.core.generated.resources.Res
import swiftshare.ui.core.generated.resources.inter_bold
import swiftshare.ui.core.generated.resources.inter_medium
import swiftshare.ui.core.generated.resources.inter_regular
import swiftshare.ui.core.generated.resources.inter_semibold


private val MontserratFontFamily
    @Composable
    get() =
        FontFamily(
            Font(Res.font.inter_regular, FontWeight.Normal),
            Font(Res.font.inter_medium, FontWeight.Medium),
            Font(Res.font.inter_semibold, FontWeight.SemiBold),
            Font(Res.font.inter_bold, FontWeight.Bold),
        )

val Typography: Typography
    @Composable
    get() {
        return Typography(
            fontFamily = MontserratFontFamily
        ).run {
            copy(
                bodySmall = bodySmall.copy(
                    fontSize = 13.sp
                ),
                labelMedium = labelMedium.copy(
                    fontSize = 13.0.sp
                ),
                titleLarge = titleLarge.copy(
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.4.sp,
                    fontSize = 21.sp
                ),
                titleMedium = titleMedium.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.0.sp,
                    letterSpacing = 0.3.sp,
                ),
                headlineSmall = headlineSmall.copy(
                    fontSize = 23.0.sp,
                    letterSpacing = 0.2.sp,
                ),
                labelLarge = labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            )
        }
    }