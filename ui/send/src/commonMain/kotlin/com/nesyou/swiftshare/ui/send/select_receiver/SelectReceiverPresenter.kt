package com.nesyou.swiftshare.ui.send.select_receiver

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.appxup.swiftshare.ui.core.components.LocalSnackbarHostState
import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.request_denied
import com.nesyou.swiftshare.common.resources.request_timeout
import com.nesyou.swiftshare.data.connection.mappers.toDevice
import com.nesyou.swiftshare.data.connection.models.RequestResult
import com.nesyou.swiftshare.data.connection.repositories.DiscoveryRepository
import com.nesyou.swiftshare.ui.navigation.QRScannerScreen
import com.nesyou.swiftshare.ui.navigation.SelectReceiverScreen
import com.nesyou.swiftshare.ui.send.overlays.WaitRequestOverlay
import com.nesyou.swiftshare.ui.shared.utils.localizedMessage
import com.slack.circuit.overlay.LocalOverlayHost
import com.slack.circuit.overlay.OverlayHost
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.ExperimentalCircuitApi
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.internal.rememberStableCoroutineScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.rememberAnsweringNavigator
import com.slack.circuit.runtime.screen.Screen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.getString

@Inject
class SelectReceiverPresenter(
    @Assisted private val navigator: Navigator,
    @Assisted private val ids: List<Long>,
    private val discoveryRepository: DiscoveryRepository,
) : Presenter<SelectReceiverState> {

    private var sendJob: Job? = null

    @OptIn(ExperimentalCircuitApi::class)
    @Composable
    override fun present(): SelectReceiverState {
        val overlayHost = LocalOverlayHost.current
        val snackbarHostState = LocalSnackbarHostState.current
        val scope = rememberStableCoroutineScope()
        val devices by remember(discoveryRepository::connectedDevices)
            .collectAsStateWithLifecycle(emptyList())
        val qrScreenNavigator =
            rememberAnsweringNavigator<QRScannerScreen.Result>(fallbackNavigator = navigator) {
                scope.launch {
                    val info = discoveryRepository.getFullDeviceInfo(it.data)
                    sendToDevice(
                        overlayHost = overlayHost,
                        snackbarHostState = snackbarHostState,
                        device = info?.toDevice(),
                        scope = scope
                    )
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
                    sendToDevice(
                        overlayHost = overlayHost,
                        snackbarHostState = snackbarHostState,
                        device = event.to,
                        scope = scope
                    )
                }
            }
        }
    }

    private fun sendToDevice(
        overlayHost: OverlayHost,
        scope: CoroutineScope,
        device: Device?,
        snackbarHostState: SnackbarHostState
    ) {
        if (device == null || sendJob?.isActive == true)
            return

        sendJob = scope.launch parent@{
            val waitJob = launch {
                overlayHost.show(WaitRequestOverlay())

                discoveryRepository.cancelRequest(device)

                this@parent.cancel()
            }

            val result = discoveryRepository.sendRequest(device)

            waitJob.cancel()

            val errorMsg = when (result) {
                RequestResult.Accepted -> null
                RequestResult.Denied -> Res.string.request_denied
                is RequestResult.Error -> result.throwable.localizedMessage()
                RequestResult.Timeout -> Res.string.request_timeout
            }

            if (errorMsg != null) {
                scope.launch {
                    snackbarHostState.showSnackbar(getString(errorMsg))
                }
            }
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
