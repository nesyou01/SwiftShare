package com.nesyou.swiftshare.data.connection.models

import com.nesyou.swiftshare.common.domain.models.DeviceInfo
import com.nesyou.swiftshare.common.domain.models.DeviceType
import kotlinx.serialization.Serializable


@Serializable
data class FullDeviceInfo(
    override val name: String?,
    override val type: DeviceType?,
    override val port: Int?,
    val address: String,
    val code: String
) : DeviceInfo
