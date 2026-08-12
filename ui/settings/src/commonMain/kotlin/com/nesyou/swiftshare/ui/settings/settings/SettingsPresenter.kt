package com.nesyou.swiftshare.ui.settings.settings

import androidx.compose.runtime.Composable
import com.nesyou.swiftshare.data.settings.repositories.SettingsRepository
import com.nesyou.swiftshare.ui.navigation.SettingsScreen
import com.nesyou.swiftshare.ui.settings.LocalAppSettings
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class SettingsPresenter(
    @Assisted private val navigator: Navigator,
    private val settingsRepository: SettingsRepository
) : Presenter<SettingsState> {

    @Composable
    override fun present(): SettingsState {
        val settings = LocalAppSettings.current

        return SettingsState(
            settings = settings
        ) { event ->
            when (event) {

                else -> {}
            }
        }
    }
}


@Inject
class SettingsPresenterFactory(
    private val mainPresenter: (Navigator) -> SettingsPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is SettingsScreen -> mainPresenter(navigator)
        else -> null
    }

}
