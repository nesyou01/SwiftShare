package com.nesyou.swiftshare.data.connection.services

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.net.wifi.WifiManager
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.connection.services.impl.SharedShareDiscoveryService
import com.nesyou.swiftshare.data.connection.utils.resolve
import com.nesyou.swiftshare.data.connection.utils.toDevice
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformShareDiscoveryService(
    context: Context
) : SharedShareDiscoveryService() {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager
    private val wifiManager = context.applicationContext
        .getSystemService(Context.WIFI_SERVICE) as WifiManager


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
                        if (device != null)
                            addDevice(device)
                    }
                }
            }
        }

        override fun onServiceLost(info: NsdServiceInfo) {
            AppLogger.d(tag = "ShareDiscovery") { "Service lost: ${info.serviceName}" }
            val device = info.toDevice()
            if (device != null)
                removeDevice(device.address)
        }
    }

    override fun start() {
        multicastLock.acquire()
        nsdManager.discoverServices(
            NSDConstants.SERVICE_TYPE,
            NsdManager.PROTOCOL_DNS_SD,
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