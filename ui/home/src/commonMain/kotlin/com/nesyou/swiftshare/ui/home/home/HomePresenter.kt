package com.nesyou.swiftshare.ui.home.home

import androidx.compose.runtime.Composable
import com.nesyou.swiftshare.ui.navigation.FilesPickerScreen
import com.nesyou.swiftshare.ui.navigation.HomeScreen
import com.nesyou.swiftshare.ui.navigation.PairScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class HomePresenter(
    @Assisted private val navigator: Navigator,
) : Presenter<HomeState> {

    @Composable
    override fun present(): HomeState {

        return HomeState(
        ) { event ->
            when (event) {
                HomeEvent.ReceiveFiles ->
                    navigator.goTo(PairScreen)

                HomeEvent.SendFiles ->
                    navigator.goTo(FilesPickerScreen)
            }
        }
    }
}


@Inject
class HomePresenterFactory(
    private val mainPresenter: (Navigator) -> HomePresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is HomeScreen -> mainPresenter(navigator)
        else -> null
    }

}
