package com.nesyou.swiftshare.data.connection.mappers

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.models.FullDeviceInfo

fun FullDeviceInfo.toDevice() = Device(
    address = address,
    name = name,
    type = type,
    port = port
)
