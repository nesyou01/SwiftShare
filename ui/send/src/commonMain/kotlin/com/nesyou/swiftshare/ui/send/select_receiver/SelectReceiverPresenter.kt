package com.nesyou.swiftshare.ui.send.select_receiver

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.mappers.toDevice
import com.nesyou.swiftshare.data.connection.repositories.DiscoveryRepository
import com.nesyou.swiftshare.ui.navigation.QRScannerScreen
import com.nesyou.swiftshare.ui.navigation.SelectReceiverScreen
import com.nesyou.swiftshare.ui.send.overlays.WaitRequestOverlay
import com.slack.circuit.overlay.LocalOverlayHost
import com.slack.circuit.overlay.OverlayHost
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.ExperimentalCircuitApi
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.internal.rememberStableCoroutineScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.rememberAnsweringNavigator
import com.slack.circuit.runtime.screen.Screen
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class SelectReceiverPresenter(
    @Assisted private val navigator: Navigator,
    @Assisted private val ids: List<Long>,
    private val discoveryRepository: DiscoveryRepository,
) : Presenter<SelectReceiverState> {

    @OptIn(ExperimentalCircuitApi::class)
    @Composable
    override fun present(): SelectReceiverState {
        val overlayHost = LocalOverlayHost.current
        val scope = rememberStableCoroutineScope()
        val devices by remember(discoveryRepository::connectedDevices)
            .collectAsStateWithLifecycle(emptyList())
        val qrScreenNavigator =
            rememberAnsweringNavigator<QRScannerScreen.Result>(fallbackNavigator = navigator) {
                scope.launch {
                    val info = discoveryRepository.getFullDeviceInfo(it.data)
                    sendToDevice(overlayHost, info?.toDevice())
                }
            }

        DisposableEffect(Unit) {
            discoveryRepository.startDiscovery()

            onDispose { discoveryRepository.stopDiscovery() }
        }

        return SelectReceiverState(
            devices = devices
        ) { event ->
            when (event) {
                SelectReceiverEvent.PopBackStack -> navigator.pop()
                SelectReceiverEvent.ScanQRCode ->
                    qrScreenNavigator.goTo(QRScannerScreen)

                is SelectReceiverEvent.Send -> scope.launch {
                    sendToDevice(overlayHost, event.to)
                }
            }
        }
    }

    private suspend fun sendToDevice(overlayHost: OverlayHost, device: Device?) {
        if (device == null)
            return

        coroutineScope parent@{
            val waitJob = launch {
                overlayHost.show(WaitRequestOverlay())

                discoveryRepository.cancelRequest(device)

                this@parent.cancel()
            }

            val result = discoveryRepository.sendRequest(device)
            waitJob.cancel()


        }
    }
}

@Inject
class SelectReceiverPresenterFactory(
    private val mainPresenter: (Navigator, List<Long>) -> SelectReceiverPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is SelectReceiverScreen -> mainPresenter(navigator, screen.ids)
        else -> null
    }

}
