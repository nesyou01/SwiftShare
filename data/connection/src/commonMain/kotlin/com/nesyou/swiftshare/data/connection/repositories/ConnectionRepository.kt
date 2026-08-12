package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.common.domain.models.WifiInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface ConnectionRepository {
    val wifiInfo: StateFlow<WifiInfo?>


    fun getConnectedWifiSSID(): Flow<String?>
    fun registerNetworkObserver()
    fun unregisterNetworkObserver()

}