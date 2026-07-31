package com.nesyou.swiftshare.data.connection.nsd

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.net.wifi.WifiManager
import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.connection.utils.resolve
import com.nesyou.swiftshare.data.connection.utils.toDevice
import com.nesyou.swiftshare.data.core.utils.AppLogger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformShareDiscoveryService(
    context: Context
) : ShareDiscoveryService {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager
    private val wifiManager = context.applicationContext
        .getSystemService(Context.WIFI_SERVICE) as WifiManager

    private val _devices = MutableStateFlow<List<Device>>(emptyList())
    override val devices: StateFlow<List<Device>> = _devices.asStateFlow()

    private val multicastLock = wifiManager
        .createMulticastLock(NSDConstants.MULTICAST_LOCK).apply {
            setReferenceCounted(true)
        }

    private val discoveryListener = object : NsdManager.DiscoveryListener {
        override fun onStartDiscoveryFailed(type: String, code: Int) {
            AppLogger.d(tag = "ShareDiscovery") { "Start discovery failed: $code" }
        }

        override fun onStopDiscoveryFailed(type: String, code: Int) {
            AppLogger.d(tag = "ShareDiscovery") { "Stop discovery failed: $code" }
        }

        override fun onDiscoveryStarted(type: String) {
            AppLogger.d(tag = "ShareDiscovery") { "Discovery started" }
        }

        override fun onDiscoveryStopped(type: String) {
            AppLogger.d(tag = "ShareDiscovery") { "Discovery stopped" }
        }

        override fun onServiceFound(info: NsdServiceInfo) {
            AppLogger.d(tag = "ShareDiscovery") { "Service found: ${info.serviceName}" }

            when {
                info.serviceType != NSDConstants.SERVICE_TYPE -> {}

                info.serviceName.contains(NSDConstants.SERVICE_NAME) -> {
                    nsdManager.resolve(info) { resolvedInfo ->
                        val device = resolvedInfo.toDevice()
                        if (device != null) {
                            _devices.update {
                                it.toMutableList().apply {
                                    add(device)
                                }
                            }
                        }
                    }
                }
            }
        }

        override fun onServiceLost(info: NsdServiceInfo) {
            AppLogger.d(tag = "ShareDiscovery") { "Service lost: ${info.serviceName}" }
        }
    }

    override fun start() {
        multicastLock.acquire()
        nsdManager.discoverServices(
            NSDConstants.SERVICE_TYPE,
            NSDConstants.SERVICE_PROTOCOL,
            discoveryListener
        )
    }

    override fun stop() {
        nsdManager.stopServiceDiscovery(discoveryListener)

        if (multicastLock.isHeld) {
            multicastLock.release()
        }
    }
}