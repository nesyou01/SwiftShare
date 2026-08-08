package com.nesyou.swiftshare.data.connection.models

import com.nesyou.swiftshare.common.domain.models.DeviceInfo
import com.nesyou.swiftshare.common.domain.models.DeviceType
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.core.utils.currentDeviceType
import com.nesyou.swiftshare.data.core.utils.deviceName

data class ShareDeviceInfo(
    override val port: Int?,
    override val name: String? = deviceName(),
    override val type: DeviceType? = currentDeviceType(),
    val code: String?
) : DeviceInfo {

    override fun toString(): String =
        "${NSDConstants.SERVICE_NAME_PREFIX}${NSDConstants.SERVICE_NAME_DELIMITER}" +
                "${name?.take(35)}${NSDConstants.SERVICE_NAME_DELIMITER}${type?.name}" +
                "${NSDConstants.SERVICE_NAME_DELIMITER}${port}" +
                "${NSDConstants.SERVICE_NAME_DELIMITER}${code}"


    companion object {
        fun fromServiceName(value: String): ShareDeviceInfo {
            val list = value.split(NSDConstants.SERVICE_NAME_DELIMITER)

            return ShareDeviceInfo(
                name = list.getOrNull(1),
                type = list.getOrNull(2)?.let { DeviceType.valueOf(it) },
                port = list.getOrNull(3)?.toIntOrNull(),
                code = list.getOrNull(4),
            )
        }
    }

}


