package com.nesyou.swiftshare.data.connection.nsd

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformShareDiscovery(
    context: Context
) : ShareDiscovery {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager


    private object NSDResolveListener : NsdManager.ResolveListener {
        override fun onResolveFailed(info: NsdServiceInfo, code: Int) {
            AppLogger.e(tag = "UNESS") { "Resolve failed: $code" }
        }

        override fun onServiceResolved(info: NsdServiceInfo) {
            val host = info.host.hostAddress
            val port = info.port

            AppLogger.d(tag = "UNESS") { "Resolved: $host:$port" }
        }
    }

    private object NSDDiscoveryListener : NsdManager.DiscoveryListener {
        override fun onStartDiscoveryFailed(type: String, code: Int) {
            AppLogger.d(tag = "UNESS") { "Start discovery failed: $code" }
        }

        override fun onStopDiscoveryFailed(type: String, code: Int) {
            AppLogger.d(tag = "UNESS") { "Stop discovery failed: $code" }
        }

        override fun onDiscoveryStarted(type: String) {
            AppLogger.d(tag = "UNESS") { "Discovery started" }
        }

        override fun onDiscoveryStopped(type: String) {
            AppLogger.d(tag = "UNESS") { "Discovery stopped" }
        }

        override fun onServiceFound(info: NsdServiceInfo) {
            AppLogger.i(tag = "UNESS") { "Service found: ${info.serviceName}" }

            when {
                info.serviceType != "_http._tcp." -> {
                    // Different type, ignore
                }

                info.serviceName.contains("MyFileShare") -> {
                    // This is our service — resolve it to get IP + port
//                    nsdManager.resolveService(info, resolveListener!!)
                }
            }
        }

        override fun onServiceLost(info: NsdServiceInfo) {
            AppLogger.i(tag = "UNESS") { "Service lost: ${info.serviceName}" }
        }
    }

    override fun start() {
        nsdManager.discoverServices(
            "_http._tcp.",
            NsdManager.PROTOCOL_DNS_SD,
            NSDDiscoveryListener
        )
    }

    override fun stop() {
        nsdManager.stopServiceDiscovery(NSDDiscoveryListener)
    }
}