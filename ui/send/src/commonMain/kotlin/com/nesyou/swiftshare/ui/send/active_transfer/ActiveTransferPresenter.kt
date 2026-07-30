package com.nesyou.swiftshare.ui.send.active_transfer

import androidx.compose.runtime.Composable
import com.nesyou.swiftshare.ui.navigation.ActiveTransferScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class ActiveTransferPresenter(
    @Assisted private val navigator: Navigator,
) : Presenter<ActiveTransferState> {

    @Composable
    override fun present(): ActiveTransferState {

        return ActiveTransferState(
        ) { event ->
            when (event) {
                ActiveTransferEvent.PopBackStack -> navigator.pop()
            }
        }
    }
}


@Inject
class ActiveTransferPresenterFactory(
    private val activeTransferPresenter: (Navigator) -> ActiveTransferPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is ActiveTransferScreen -> activeTransferPresenter(navigator)
        else -> null
    }

}
