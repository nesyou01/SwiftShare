package com.nesyou.swiftshare.ui.receive.pair

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.appxup.swiftshare.ui.core.components.ObserveAsEvent
import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import com.nesyou.swiftshare.data.connection.repositories.BroadcastRepository
import com.nesyou.swiftshare.data.connection.repositories.ConnectionRepository
import com.nesyou.swiftshare.ui.navigation.PairScreen
import com.nesyou.swiftshare.ui.receive.overlays.ReceiveFilesRequestAction
import com.nesyou.swiftshare.ui.receive.overlays.ReceiveFilesRequestOverlay
import com.slack.circuit.overlay.LocalOverlayHost
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class PairPresenter(
    @Assisted private val navigator: Navigator,
    private val broadcastRepository: BroadcastRepository,
    private val connectionRepository: ConnectionRepository
) : Presenter<PairState> {

    @Composable
    override fun present(): PairState {
        val overlayHost = LocalOverlayHost.current
        var code by rememberSaveable { mutableStateOf<String?>(null) }
        var qrData by rememberSaveable { mutableStateOf<String?>(null) }
        val wifiSSID by remember(connectionRepository::getConnectedWifiSSID)
            .collectAsStateWithLifecycle(null)

        LaunchedEffect(Unit) {
            code = broadcastRepository.startBroadcast()
            try {
                qrData = broadcastRepository.getQRData(code!!)
            } catch (_: Exception) {
                qrData = ""
            }
        }

        DisposableEffect(Unit) {
            onDispose { broadcastRepository.stopBroadcast() }
        }

        ObserveAsEvent(broadcastRepository.event) { event ->
            when (event) {
                is ReceiveEvent.ReceiveRequestEvent -> {
                    when (overlayHost.show(ReceiveFilesRequestOverlay(event.data))) {
                        ReceiveFilesRequestAction.Accept ->
                            broadcastRepository.acceptReceive(event.id)

                        ReceiveFilesRequestAction.Dismiss, ReceiveFilesRequestAction.Decline ->
                            broadcastRepository.declineReceive(event.id)
                    }
                }

                else -> Unit
            }
        }


        return PairState(
            code = code,
            qrData = qrData,
            wifiSSID = wifiSSID
        ) { event ->
            when (event) {
                PairEvent.PopBackStack -> navigator.pop()
            }
        }
    }
}


@Inject
class PairPresenterFactory(
    private val pairPresenter: (Navigator) -> PairPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is PairScreen -> pairPresenter(navigator)
        else -> null
    }

}
