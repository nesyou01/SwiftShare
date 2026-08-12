package com.nesyou.swiftshare.data.connection.utils

import com.nesyou.swiftshare.common.domain.models.WifiInfo
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import me.tatarka.inject.annotations.Inject
import platform.Foundation.NSTimer
import platform.SystemConfiguration.CNCopyCurrentNetworkInfo
import platform.SystemConfiguration.CNCopySupportedInterfaces

@Inject
class PlatformWifiNetworkCallback : WifiNetworkCallback {
    private val _wifiInfo = MutableStateFlow<WifiInfo?>(null)
    override val wifiInfo: StateFlow<WifiInfo?> = _wifiInfo.asStateFlow()

    private var timer: NSTimer? = null
    private var lastSsid: String? = null

    override fun register() {
        if (timer != null)
            return
        // Poll every 3 seconds — iOS has no native WiFi callback API
        timer = NSTimer.scheduledTimerWithTimeInterval(
            interval = 3.0,
            repeats = true
        ) { _ ->
            val ssid = fetchSSID()
            // Only emit if state changed
            if (ssid != lastSsid) {
                lastSsid = ssid
                _wifiInfo.value = WifiInfo(ssid = ssid, isConnected = ssid != null)
            }
        }
        // Fire immediately on first register
        val ssid = fetchSSID()
        lastSsid = ssid
        _wifiInfo.value = WifiInfo(ssid = ssid, isConnected = ssid != null)
    }

    override fun unregister() {
        timer?.invalidate()
        timer = null
        lastSsid = null
    }

    @OptIn(ExperimentalForeignApi::class)
    private fun fetchSSID(): String? {
        val interfaces = CNCopySupportedInterfaces() ?: return null
        val interfaceList = interfaces as? List<*> ?: return null

        for (iface in interfaceList) {
            val info = CNCopyCurrentNetworkInfo(iface as platform.CoreFoundation.CFStringRef)
                ?: continue
            val dict = info as? Map<*, *> ?: continue
            val ssid = dict["SSID"] as? String
            if (!ssid.isNullOrBlank()) return ssid
        }
        return null
    }
}