package com.nesyou.swiftshare.data.connection.utils

import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.os.Build
import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.models.ShareDeviceInfo
import com.nesyou.swiftshare.data.core.utils.AppLogger
import java.net.Inet4Address
import kotlin.contracts.ExperimentalContracts

@Suppress("DEPRECATION")
fun NsdManager.resolve(
    info: NsdServiceInfo,
    serviceResolved: (NsdServiceInfo?) -> Unit
) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        val serviceInfoCallback =
            object : NsdManager.ServiceInfoCallback {
                override fun onServiceInfoCallbackRegistrationFailed(errorCode: Int) {
                    AppLogger.w(tag = "ShareDiscovery") { "Service Info Callback failed: $errorCode" }
                }

                override fun onServiceInfoCallbackUnregistered() {
                    AppLogger.d(tag = "ShareDiscovery") { "Service Info Callback Unregistered" }
                }

                override fun onServiceLost() {
                }

                override fun onServiceUpdated(serviceInfo: NsdServiceInfo) {
                    AppLogger.d(tag = "ShareDiscovery") { "Service Resolved" }

                    serviceResolved(serviceInfo)
                }
            }

        registerServiceInfoCallback(
            info,
            Runnable::run,
            serviceInfoCallback
        )
    } else {
        val resolveListener =
            object : NsdManager.ResolveListener {
                override fun onResolveFailed(
                    serviceInfo: NsdServiceInfo?,
                    errorCode: Int
                ) {
                    AppLogger.w(tag = "ShareDiscovery") { "Resolve Failed: $errorCode" }
                }

                override fun onServiceResolved(serviceInfo: NsdServiceInfo?) {
                    AppLogger.d(tag = "ShareDiscovery") { "Service Resolved" }

                    serviceResolved(serviceInfo)
                }
            }
        resolveService(
            info,
            resolveListener
        )
    }

}


@OptIn(ExperimentalContracts::class)
@Suppress("DEPRECATION")
fun NsdServiceInfo?.toDevice(): Device? {
    if (this == null)
        return null

    val address = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        hostAddresses.firstOrNull { it is Inet4Address }?.hostAddress
    else
        host.hostAddress

    val info = ShareDeviceInfo.fromServiceName(serviceName)

    return Device(
        address = address ?: return null,
        name = info.name,
        type = info.type,
        port = info.port ?: 80 // TODO handle null
    )
}
