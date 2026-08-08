package com.nesyou.swiftshare.data.connection.utils

import kotlinx.cinterop.CPointerVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.pointed
import kotlinx.cinterop.ptr
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.toKString
import kotlinx.cinterop.usePinned
import kotlinx.cinterop.value
import platform.darwin.freeifaddrs
import platform.darwin.getifaddrs
import platform.darwin.ifaddrs
import platform.darwin.inet_ntop
import platform.posix.AF_INET
import platform.posix.sockaddr_in

@OptIn(ExperimentalForeignApi::class)
actual suspend fun getWifiIpAddress(): String? =
    memScoped {
        val ptr = alloc<CPointerVar<ifaddrs>>()

        if (getifaddrs(ptr.ptr) != 0) return@memScoped null

        try {
            var current = ptr.value

            while (current != null) {
                val info = current.pointed

                if (info.ifa_name?.toKString() == "en0" &&
                    info.ifa_addr != null &&
                    info.ifa_addr!!.pointed.sa_family.toInt() == AF_INET
                ) {
                    val addr = info.ifa_addr!!.reinterpret<sockaddr_in>().pointed
                    val buffer = ByteArray(16)

                    buffer.usePinned {
                        inet_ntop(AF_INET, addr.sin_addr.ptr, it.addressOf(0), 16u)
                            ?.toKString()
                            ?.let { return@memScoped it }
                    }
                }

                current = info.ifa_next
            }

            null
        } finally {
            freeifaddrs(ptr.value)
        }
    }