import SwiftUI
import Shared

class AppDelegate: NSObject, UIApplicationDelegate {
    lazy var applicationComponent: IosAppComponent = IosAppComponent.companion.create()
   

    func application(
        _: UIApplication,
        didFinishLaunchingWithOptions _: [UIApplication.LaunchOptionsKey: Any]? = nil
    ) -> Bool {
        PlatformServer_iosKt.iosLocalServerProvider(server: PlatformLocalServer(appRouting: applicationComponent.appRouting))
        return true
    }

    func application(
        _: UIApplication,
        open url: URL,
        options _: [UIApplication.OpenURLOptionsKey: Any] = [:]
    ) -> Bool {
        return false
    }
}

