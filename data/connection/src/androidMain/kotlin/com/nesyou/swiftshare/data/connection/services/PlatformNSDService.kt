package com.nesyou.swiftshare.data.connection.services

import android.app.Service
import android.content.Intent
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.os.IBinder
import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.connection.models.ShareDeviceInfo
import com.nesyou.swiftshare.data.core.utils.AppLogger

class PlatformNSDService : Service() {
    private val nsdManager by lazy { getSystemService(NSD_SERVICE) as NsdManager }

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

    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        onDestroy()
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            nsdManager.unregisterService(registrationListener)
        } catch (_: Exception) {
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val serverPort = intent!!.getIntExtra(PlatformShareBroadcastService.PORT_KEY, -1)
            .takeIf { it != -1 } ?: error("Port is require")
        val code = intent.getStringExtra(PlatformShareBroadcastService.CODE_KEY)
            ?: error("Code is require")

        val serviceInfo = NsdServiceInfo().apply {
            serviceName = ShareDeviceInfo(port = serverPort, code = code).toString()
            serviceType = NSDConstants.SERVICE_TYPE
            port = NSDConstants.SERVICE_PORT
        }

        try {
            nsdManager.registerService(
                serviceInfo,
                NsdManager.PROTOCOL_DNS_SD,
                registrationListener
            )
        } catch (e: Exception) {
            AppLogger.e(e, "NSDService")
        }

        return super.onStartCommand(intent, flags, startId)
    }

    override fun onBind(intent: Intent?): IBinder? = null
}