package com.nesyou.swiftshare.common.domain.models

data class Device(
    val address: String,
    override val name: String?,
    override val type: DeviceType?,
    override val port: Int?
) : DeviceInfo {

    val host get() = "https://" + address + ':' + requireNotNull(port)

}
