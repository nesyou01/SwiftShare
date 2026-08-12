package com.nesyou.swiftshare.data.connection.utils

import com.nesyou.swiftshare.common.domain.models.WifiInfo
import kotlinx.coroutines.flow.StateFlow

interface WifiNetworkCallback {

    val wifiInfo: StateFlow<WifiInfo?>

    fun register()
    fun unregister()

}
