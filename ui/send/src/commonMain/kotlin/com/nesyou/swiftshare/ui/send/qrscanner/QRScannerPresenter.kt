package com.nesyou.swiftshare.ui.send.qrscanner

import androidx.compose.runtime.Composable
import com.nesyou.swiftshare.ui.navigation.QRScannerScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class QRScannerPresenter(
    @Assisted private val navigator: Navigator,
) : Presenter<QRScannerState> {

    @Composable
    override fun present(): QRScannerState {

        return QRScannerState(
        ) { event ->
            when (event) {
                QRScannerEvent.PopBackStack -> navigator.pop()
            }
        }
    }
}


@Inject
class QRScannerPresenterFactory(
    private val qrScannerPresenter: (Navigator) -> QRScannerPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is QRScannerScreen -> qrScannerPresenter(navigator)
        else -> null
    }

}
