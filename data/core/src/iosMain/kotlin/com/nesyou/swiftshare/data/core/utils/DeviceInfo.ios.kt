package com.nesyou.swiftshare.data.core.utils

import platform.UIKit.UIDevice
import com.nesyou.swiftshare.common.domain.models.DeviceType

actual fun deviceName(): String =
    UIDevice.currentDevice.name

actual fun currentDeviceType(): DeviceType = DeviceType.IOS