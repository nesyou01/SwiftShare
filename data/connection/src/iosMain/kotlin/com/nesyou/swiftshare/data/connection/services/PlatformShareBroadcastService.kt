package com.nesyou.swiftshare.data.connection.services

import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.connection.models.ShareDeviceInfo
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject
import platform.Foundation.NSNetService
import platform.Foundation.NSNetServiceDelegateProtocol
import platform.darwin.NSObject

@Inject
class PlatformShareBroadcastService : ShareBroadcastService {
    private var netService: NSNetService? = null
    private val delegate = ShareNetServiceDelegate()

    override fun start(serverPort: Int, code: String) {
        netService = NSNetService(
            domain = "",
            type = NSDConstants.SERVICE_TYPE,
            name = ShareDeviceInfo(port = serverPort, code = code).toString(),
            port = NSDConstants.SERVICE_PORT
        ).apply {
            setDelegate(this@PlatformShareBroadcastService.delegate)
            publish()
        }
    }

    override fun stop() {
        netService?.stop()
        netService = null
    }
}

class ShareNetServiceDelegate : NSObject(), NSNetServiceDelegateProtocol {
    override fun netServiceDidPublish(sender: NSNetService) {
        AppLogger.d(tag = "ShareBroadcast") { "Service registered: ${sender.name}" }
    }

    override fun netService(sender: NSNetService, didNotPublish: Map<Any?, *>) {
        AppLogger.e(tag = "ShareBroadcast") { "Registration failed: $didNotPublish" }
    }

    override fun netServiceDidStop(sender: NSNetService) {
        AppLogger.d(tag = "ShareBroadcast") { "Service unregistered" }
    }
}