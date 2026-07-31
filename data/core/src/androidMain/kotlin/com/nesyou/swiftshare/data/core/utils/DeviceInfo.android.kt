package com.nesyou.swiftshare.data.core.utils

import android.os.Build
import com.nesyou.swiftshare.common.domain.models.DeviceType

actual fun deviceName(): String =
    "${Build.MANUFACTURER} ${Build.MODEL}".trim()

actual fun currentDeviceType(): DeviceType = DeviceType.ANDROID