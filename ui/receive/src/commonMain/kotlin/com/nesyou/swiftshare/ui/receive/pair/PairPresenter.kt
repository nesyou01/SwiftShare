package com.nesyou.swiftshare.ui.receive.pair

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import com.appxup.swiftshare.ui.core.components.ObserveAsEvent
import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import com.nesyou.swiftshare.data.connection.repositories.BroadcastRepository
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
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
    private val connectionRequestService: ConnectionRequestService
) : Presenter<PairState> {

    @Composable
    override fun present(): PairState {
        val overlayHost = LocalOverlayHost.current

        LaunchedEffect(Unit) {
            broadcastRepository.startBroadcast()
        }

        DisposableEffect(Unit) {
            onDispose { broadcastRepository.stopBroadcast() }
        }

        ObserveAsEvent(connectionRequestService.receiveEvent) { event ->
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
