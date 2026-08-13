package com.nesyou.swiftshare.ui.root.app

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import com.appxup.swiftshare.ui.core.components.AppSnackbarHost
import com.appxup.swiftshare.ui.core.components.LocalSnackbarHostState
import com.appxup.swiftshare.ui.core.theme.AppTheme
import com.nesyou.swiftshare.data.connection.repositories.ConnectionRepository
import com.nesyou.swiftshare.data.settings.repositories.SettingsRepository
import com.nesyou.swiftshare.ui.navigation.MainScreen
import com.nesyou.swiftshare.ui.root.utils.rememberCircuitNavigator
import com.nesyou.swiftshare.ui.shared.LocalAppSettings
import com.nesyou.swiftshare.ui.shared.LocalWifiSSID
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
    private val imageLoader: ImageLoader,
    private val settingsRepository: SettingsRepository,
    private val connectionRepository: ConnectionRepository
) : AppContent {

    @Composable
    override operator fun invoke() {
        val navStack = rememberSaveableNavStack(MainScreen)
        val navigator = rememberCircuitNavigator(navStack)
        val decoratorFactory = remember { GestureNavigationDecorationFactory() }
        val hostState = remember { SnackbarHostState() }

        val appSettings by remember(settingsRepository::getAppSettingsFlow)
            .collectAsStateWithLifecycle(null)
        val wifiSSID by remember(connectionRepository::getConnectedWifiSSID)
            .collectAsStateWithLifecycle(null)

        setSingletonImageLoaderFactory { imageLoader }

        AppTheme {
            Surface {
                ContentWithOverlays {
                    CompositionLocalProvider(
                        LocalSnackbarHostState provides hostState,
                        LocalAppSettings provides appSettings,
                        LocalWifiSSID provides wifiSSID
                    ) {
                        CircuitCompositionLocals(circuit) {
                            NavigableCircuitContent(
                                navigator = navigator,
                                navStack = navStack,
                                decoratorFactory = decoratorFactory,
                            )
                        }
                    }
                }

                AppSnackbarHost(
                    hostState = hostState
                )
            }
        }
    }

}
