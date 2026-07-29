package com.nesyou.swiftshare.ui.root.app

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import com.appxup.swiftshare.ui.core.theme.AppTheme
import com.nesyou.swiftshare.ui.navigation.SelectReceiverScreen
import com.nesyou.swiftshare.ui.root.utils.rememberCircuitNavigator
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.NavigableCircuitContent
import com.slack.circuit.foundation.navstack.rememberSaveableNavStack
import com.slack.circuit.overlay.ContentWithOverlays
import com.slack.circuitx.gesturenavigation.GestureNavigationDecorationFactory
import me.tatarka.inject.annotations.Inject

@Inject
class SharedAppContent(
    private val circuit: Circuit,
    private val imageLoader: ImageLoader
) : AppContent {

    @Composable
    override operator fun invoke() {
        val navStack = rememberSaveableNavStack(SelectReceiverScreen)
        val navigator = rememberCircuitNavigator(navStack)
        val decoratorFactory = remember(navigator) {
            GestureNavigationDecorationFactory()
        }

        setSingletonImageLoaderFactory { imageLoader }

        AppTheme {
            Surface {
                ContentWithOverlays {
                    CircuitCompositionLocals(circuit) {
                        NavigableCircuitContent(
                            navigator = navigator,
                            navStack = navStack,
                            decoratorFactory = decoratorFactory,
                        )
                    }
                }
            }
        }
    }

}
