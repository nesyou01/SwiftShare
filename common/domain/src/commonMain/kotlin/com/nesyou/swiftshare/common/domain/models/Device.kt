package com.nesyou.swiftshare.common.domain.models

data class Device(
    val address: String,
    val name: String?,
    val type: DeviceType?,
    val port: Int?
) {

    val host get() = "https://" + address + ':' + requireNotNull(port)

}
