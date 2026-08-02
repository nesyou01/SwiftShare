package com.nesyou.swiftshare.data.connection.services

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.connection.models.ShareDeviceInfo
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformShareBroadcastService(context: Context) : ShareBroadcastService {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager

    private val registrationListener = object : NsdManager.RegistrationListener {
        override fun onRegistrationFailed(info: NsdServiceInfo, code: Int) {
            AppLogger.e(tag = "ShareBroadcast") { "Registration failed: $code" }
        }

        override fun onUnregistrationFailed(info: NsdServiceInfo, code: Int) {
            AppLogger.e(tag = "ShareBroadcast") { "Unregistration failed: $code" }
        }

        override fun onServiceRegistered(info: NsdServiceInfo) {
            AppLogger.d(tag = "ShareBroadcast") { "Service registered: ${info.serviceName}" }
        }

        override fun onServiceUnregistered(info: NsdServiceInfo) {
            AppLogger.d(tag = "ShareBroadcast") { "Service unregistered" }
        }
    }

    override fun start(serverPort: Int) {
        val serviceInfo = NsdServiceInfo().apply {
            serviceName = ShareDeviceInfo(serverPort).toString()
            serviceType = NSDConstants.SERVICE_TYPE
            port = NSDConstants.SERVICE_PORT
        }

        nsdManager.registerService(
            serviceInfo,
            NsdManager.PROTOCOL_DNS_SD,
            registrationListener
        )
    }

    override fun stop() {
        nsdManager.unregisterService(registrationListener)
    }
}