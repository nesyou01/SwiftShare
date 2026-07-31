package com.nesyou.swiftshare.data.connection.contants

import android.net.nsd.NsdManager

object NSDConstants {

    const val SERVICE_NAME = "SwiftShareService"

    const val SERVICE_TYPE = "_http._tcp."

    const val SERVICE_PORT = 9834

    const val SERVICE_PROTOCOL = NsdManager.PROTOCOL_DNS_SD

    const val MULTICAST_LOCK = "SwiftShareLock"

}