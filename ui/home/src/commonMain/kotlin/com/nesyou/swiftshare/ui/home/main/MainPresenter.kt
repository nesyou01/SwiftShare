package com.nesyou.swiftshare.ui.home.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.nesyou.swiftshare.data.connection.repositories.ConnectionRepository
import com.nesyou.swiftshare.ui.navigation.MainScreen
import com.slack.circuit.foundation.onNavEvent
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import dev.icerock.moko.permissions.location.LocationPermission
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class MainPresenter(
    @Assisted private val navigator: Navigator,
    private val connectionRepository: ConnectionRepository
) : Presenter<MainState> {

    @Composable
    override fun present(): MainState {
        var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
        val factory = rememberPermissionsControllerFactory()
        val permissionsController =
            remember(factory) { factory.createPermissionsController() }

        BindEffect(permissionsController)

        LaunchedEffect(Unit) {
            try {
                permissionsController.providePermission(LocationPermission)
                connectionRepository.registerNetworkObserver()
            } catch (_: Exception) {
            }
        }

        return MainState(
            selectedIndex = selectedIndex,
        ) { event ->
            when (event) {
                is MainEvent.ChangeNavIndex -> selectedIndex = event.index
                is MainEvent.NestedNav -> navigator.onNavEvent(event.nestedEvent)
            }
        }
    }
}


@Inject
class MainPresenterFactory(
    private val mainPresenter: (Navigator) -> MainPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is MainScreen -> mainPresenter(navigator)
        else -> null
    }

}
