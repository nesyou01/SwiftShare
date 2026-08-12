package com.nesyou.swiftshare.data.connection.utils

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.net.wifi.WifiManager
import android.os.Build
import com.nesyou.swiftshare.common.domain.models.WifiInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import me.tatarka.inject.annotations.Inject
import android.net.wifi.WifiInfo as AndroidWifiInfo

@Inject
class PlatformWifiNetworkCallback(
    private val context: Context
) : WifiNetworkCallback {

    private val _wifiInfo = MutableStateFlow<WifiInfo?>(null)
    override val wifiInfo: StateFlow<WifiInfo?> = _wifiInfo.asStateFlow()
    private var connectivityManager: ConnectivityManager = context.getSystemService(
        Context.CONNECTIVITY_SERVICE
    ) as ConnectivityManager
    private var networkCallback: ConnectivityManager.NetworkCallback? = null


    @SuppressLint("MissingPermission")
    override fun register() {
        if (networkCallback != null)
            return

        val request = NetworkRequest.Builder()
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .build()

        networkCallback = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // API 31+
            object : ConnectivityManager.NetworkCallback(
                FLAG_INCLUDE_LOCATION_INFO
            ) {
                override fun onCapabilitiesChanged(
                    network: Network,
                    capabilities: NetworkCapabilities
                ) {
                    val wifiInfo = capabilities.transportInfo as? AndroidWifiInfo
                    val ssid = wifiInfo?.ssid?.removeSurrounding("\"")
                        ?.takeIf { it != "<unknown ssid>" }
                    _wifiInfo.value = WifiInfo(ssid = ssid, isConnected = true)
                }

                override fun onLost(network: Network) {
                    _wifiInfo.value = WifiInfo(ssid = null, isConnected = false)
                }
            }
        } else {
            // Below API 31
            object : ConnectivityManager.NetworkCallback() {
                override fun onAvailable(network: Network) {
                    val wifiManager = context?.applicationContext
                        ?.getSystemService(Context.WIFI_SERVICE)
                            as? WifiManager
                    val ssid = wifiManager?.connectionInfo?.ssid
                        ?.removeSurrounding("\"")
                        ?.takeIf { it != "<unknown ssid>" }
                    _wifiInfo.value = WifiInfo(ssid = ssid, isConnected = true)
                }

                override fun onLost(network: Network) {
                    _wifiInfo.value = WifiInfo(ssid = null, isConnected = false)
                }
            }
        }

        connectivityManager.registerNetworkCallback(request, networkCallback!!)
    }

    override fun unregister() {
        networkCallback?.let {
            connectivityManager.unregisterNetworkCallback(it)
            networkCallback = null
        }
    }
}