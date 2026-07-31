package com.nesyou.swiftshare.data.connection.services

import com.nesyou.swiftshare.data.connection.contants.NSDConstants
import com.nesyou.swiftshare.data.connection.services.impl.SharedShareDiscoveryService
import com.nesyou.swiftshare.data.connection.utils.toDevice
import com.nesyou.swiftshare.data.core.utils.AppLogger
import me.tatarka.inject.annotations.Inject
import platform.Foundation.NSNetService
import platform.Foundation.NSNetServiceBrowser
import platform.Foundation.NSNetServiceBrowserDelegateProtocol
import platform.Foundation.NSNetServiceDelegateProtocol
import platform.darwin.NSObject

@Inject
class PlatformShareDiscoveryService : SharedShareDiscoveryService() {
    private val browser = NSNetServiceBrowser()
    private val delegate = ShareNetServiceBrowserDelegate(this)

    override fun start() {
        browser.delegate = delegate
        browser.searchForServicesOfType(
            NSDConstants.SERVICE_TYPE,
            inDomain = ""
        )
        AppLogger.d(tag = "ShareDiscovery") { "Discovery started" }
    }

    override fun stop() {
        browser.stop()
        browser.delegate = null
        AppLogger.d(tag = "ShareDiscovery") { "Discovery stopped" }
    }
}

class ShareNetServiceBrowserDelegate(
    private val shareDiscoveryService: PlatformShareDiscoveryService
) : NSObject(), NSNetServiceBrowserDelegateProtocol {

    override fun netServiceBrowser(
        browser: NSNetServiceBrowser,
        didRemoveDomain: String,
        moreComing: Boolean
    ) {
        AppLogger.d(tag = "ShareDiscovery") { "Service lost: ${didRemoveDomain}" }

        shareDiscoveryService.removeDevice(didRemoveDomain)
    }

    override fun netServiceBrowser(
        browser: NSNetServiceBrowser,
        didFindService: NSNetService,
        moreComing: Boolean
    ) {
        AppLogger.d(tag = "ShareDiscovery") { "Service found: ${didFindService.name}" }
        if (!didFindService.name.contains(NSDConstants.SERVICE_NAME_PREFIX)) return
        didFindService.delegate = ServiceResolveDelegate(shareDiscoveryService)
        didFindService.resolveWithTimeout(5.0)
    }

    override fun netServiceBrowser(
        browser: NSNetServiceBrowser,
        didNotSearch: Map<Any?, *>
    ) {
        AppLogger.d(tag = "ShareDiscovery") { "Start discovery failed: $didNotSearch" }
    }
}

class ServiceResolveDelegate(
    private val shareDiscoveryService: PlatformShareDiscoveryService
) : NSObject(), NSNetServiceDelegateProtocol {

    override fun netServiceDidResolveAddress(sender: NSNetService) {
        AppLogger.d(tag = "ShareDiscovery") { "Service resolved: ${sender.name}" }

        sender.toDevice()?.let {
            shareDiscoveryService.addDevice(it, sender.name)
        }
    }

    override fun netService(sender: NSNetService, didNotResolve: Map<Any?, *>) {
        AppLogger.e(tag = "ShareDiscovery") { "Failed to resolve: ${sender.name} — $didNotResolve" }
    }
}

