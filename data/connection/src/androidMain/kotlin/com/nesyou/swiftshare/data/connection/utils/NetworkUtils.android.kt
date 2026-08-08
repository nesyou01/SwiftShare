package com.nesyou.swiftshare.data.connection.utils

import java.net.Inet4Address
import java.net.NetworkInterface

actual suspend fun getWifiIpAddress(): String? =
    NetworkInterface.getNetworkInterfaces()
        .toList()
        .firstOrNull { it.name == "wlan0" }
        ?.inetAddresses
        ?.toList()
        ?.firstOrNull { it is Inet4Address && !it.isLoopbackAddress }
        ?.hostAddress