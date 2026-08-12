package com.nesyou.swiftshare.ui.shared

import androidx.compose.runtime.staticCompositionLocalOf
import com.nesyou.swiftshare.common.domain.models.StableAppSettings

val LocalAppSettings = staticCompositionLocalOf<StableAppSettings?> { null }
val LocalWifiSSID = staticCompositionLocalOf<String?> { null }
