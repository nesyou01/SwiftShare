package com.nesyou.swiftshare.data.connection.utils

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.models.ShareDeviceInfo
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.pointed
import kotlinx.cinterop.ptr
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toKString
import platform.Foundation.NSData
import platform.Foundation.NSNetService
import platform.darwin.inet_ntop
import platform.posix.AF_INET
import platform.posix.AF_INET6
import platform.posix.INET6_ADDRSTRLEN
import platform.posix.INET_ADDRSTRLEN
import platform.posix.sockaddr
import platform.posix.sockaddr_in
import platform.posix.sockaddr_in6

fun NSNetService.toDevice(): Device? {
    val address = resolveAddress() ?: return null
    val info = ShareDeviceInfo.fromServiceName(name)

    return Device(
        address = address,
        name = info.name,
        type = info.type,
        port = info.port
    )
}

@OptIn(ExperimentalForeignApi::class)
private fun NSNetService.resolveAddress(): String? {
    val addressDataList = addresses ?: return null

    for (addressData in addressDataList) {
        val data = addressData as? NSData ?: continue
        val bytes = data.bytes ?: continue
        val ip = bytes.reinterpret<sockaddr>().let { sa ->
            when (sa.pointed.sa_family.toInt()) {
                AF_INET -> {
                    val sa4 = bytes.reinterpret<sockaddr_in>()
                    memScoped {
                        val buf = allocArray<ByteVar>(INET_ADDRSTRLEN)
                        inet_ntop(AF_INET, sa4.pointed.sin_addr.ptr, buf, INET_ADDRSTRLEN.toUInt())
                        buf.toKString()
                    }
                }

                AF_INET6 -> {
                    val sa6 = bytes.reinterpret<sockaddr_in6>()
                    memScoped {
                        val buf = allocArray<ByteVar>(INET6_ADDRSTRLEN)
                        inet_ntop(
                            AF_INET6,
                            sa6.pointed.sin6_addr.ptr,
                            buf,
                            INET6_ADDRSTRLEN.toUInt()
                        )
                        buf.toKString()
                    }
                }

                else -> null
            }
        } ?: continue

        return ip
    }

    return null
}