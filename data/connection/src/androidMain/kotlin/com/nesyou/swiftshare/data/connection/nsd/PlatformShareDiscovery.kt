package com.nesyou.swiftshare.data.connection.nsd

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.net.wifi.WifiManager
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformShareDiscovery(
    context: Context
) : ShareDiscovery {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager
    private val wifiManager = context.applicationContext
        .getSystemService(Context.WIFI_SERVICE) as WifiManager


    private val multicastLock = wifiManager.createMulticastLock("SwiftShareLock").apply {
        setReferenceCounted(true)
    }


    private val resolveListener = object : NsdManager.ResolveListener {
        override fun onResolveFailed(info: NsdServiceInfo, code: Int) {
            AppLogger.e(tag = "ShareDiscovery") { "Resolve failed: $code" }
        }

        override fun onServiceResolved(info: NsdServiceInfo) {
            val host = info.host.hostAddress
            val port = info.port
            AppLogger.d(tag = "ShareDiscovery") { "Resolved: $host:$port" }

        }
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


            val type = info.serviceType.trimEnd('.')
            when {
                type != "_http._tcp" -> { /* ignore */
                }

                info.serviceName.contains("MyFileShare") -> {

//                    nsdManager.resolveService(info, resolveListener)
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