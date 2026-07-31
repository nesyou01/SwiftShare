package com.nesyou.swiftshare.common.domain.models

data class Device(
    val address: String,
    val name: String?,
    val type: DeviceType?
)
