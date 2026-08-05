import SwiftUI
import Shared

@main
struct iOSApp: App {
    @UIApplicationDelegateAdaptor(AppDelegate.self) var delegate

    var body: some Scene {
        WindowGroup {
            let component = IosActivityUiComponent.companion.create(
                applicationComponent: delegate.applicationComponent
            )

            ContentView(component)
        }
    }
}
