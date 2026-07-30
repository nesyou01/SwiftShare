package com.nesyou.swiftshare.data.connection.nsd

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformShareBroadcast(
    context: Context
) : ShareBroadcast {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager

    private object NSDRegistrationListener : NsdManager.RegistrationListener {
        override fun onRegistrationFailed(info: NsdServiceInfo, code: Int) {
            AppLogger.e(tag = "UNESS") { "Registration failed: $code" }
        }

        override fun onUnregistrationFailed(info: NsdServiceInfo, code: Int) {
            AppLogger.e(tag = "UNESS") { "Unregistration failed: $code" }
        }

        override fun onServiceRegistered(info: NsdServiceInfo) {
            // Note: system may rename service to avoid conflicts
            AppLogger.d(tag = "UNESS") { "Service registered: ${info.serviceName}" }
        }

        override fun onServiceUnregistered(info: NsdServiceInfo) {
            AppLogger.d(tag = "UNESS") { "Service unregistered" }
        }
    }

    override fun start(port: Int) {
        val serviceInfo = NsdServiceInfo().apply {
            serviceName = "MyFileShare"      // human-readable name
            serviceType = "_http._tcp."      // must match what client searches for
            setPort(port)
        }

        nsdManager.registerService(
            serviceInfo,
            NsdManager.PROTOCOL_DNS_SD,
            NSDRegistrationListener
        )
    }

    override fun stop() {
        nsdManager.unregisterService(NSDRegistrationListener)
    }

}