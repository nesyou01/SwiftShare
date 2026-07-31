package com.nesyou.swiftshare.data.connection.models

import com.nesyou.swiftshare.common.domain.models.DeviceType
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.core.utils.currentDeviceType
import com.nesyou.swiftshare.data.core.utils.deviceName
import kotlin.uuid.Uuid

data class ShareDeviceInfo(
    val name: String? = deviceName(),
    val type: DeviceType? = currentDeviceType()
) {

    override fun toString(): String =
        ("${NSDConstants.SERVICE_NAME_PREFIX}${NSDConstants.SERVICE_NAME_DELIMITER}" +
                "${name}${NSDConstants.SERVICE_NAME_DELIMITER}${type?.value}" +
                "${NSDConstants.SERVICE_NAME_DELIMITER}${Uuid.random()}").take(63)


    companion object {
        fun fromServiceName(value: String): ShareDeviceInfo {
            val list = value.split(NSDConstants.SERVICE_NAME_DELIMITER)

            return ShareDeviceInfo(
                name = list.getOrNull(1),
                type = list.getOrNull(2)?.let { DeviceType.from(it.toIntOrNull() ?: Int.MAX_VALUE) }
            )
        }
    }

}


