package com.nesyou.swiftshare.data.settings.mappers

import com.nesyou.swiftshare.common.domain.models.Settings
import com.nesyou.swiftshare.common.domain.models.StableAppSettings

fun Settings.toStableAppSettings(): StableAppSettings =
    StableAppSettings(
        deviceName = deviceName,
        isVisible = isVisible,
        downloadLocation = downloadLocation
    )