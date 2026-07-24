import UIKit
import SwiftUI
import Shared

struct ComposeView: UIViewControllerRepresentable {
    private let component: IosActivityUiComponent

    init(_ component: IosActivityUiComponent) {
        self.component = component
    }

    func makeUIViewController(context: Context) -> UIViewController {
        return self.component.iosContent.controller()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {
    }
}

struct ContentView: View {
    private let component: IosActivityUiComponent

    init(_ component: IosActivityUiComponent) {
        self.component = component
    }

    var body: some View {
        ComposeView(component)
            .ignoresSafeArea()
    }
}


