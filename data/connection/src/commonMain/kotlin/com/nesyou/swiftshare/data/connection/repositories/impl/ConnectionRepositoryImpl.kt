package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.common.domain.models.WifiInfo
import com.nesyou.swiftshare.data.connection.repositories.ConnectionRepository
import com.nesyou.swiftshare.data.connection.utils.WifiNetworkCallback
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import me.tatarka.inject.annotations.Inject

@Inject
class ConnectionRepositoryImpl(
    private val wifiNetworkCallback: WifiNetworkCallback
) : ConnectionRepository {

    override val wifiInfo: StateFlow<WifiInfo?>
        get() = wifiNetworkCallback.wifiInfo

    override fun getConnectedWifiSSID(): Flow<String?> =
        wifiInfo.map { info -> info?.ssid?.takeIf { info.isConnected } }

    override fun registerNetworkObserver() =
        wifiNetworkCallback.register()


    override fun unregisterNetworkObserver() =
        wifiNetworkCallback.unregister()
}
