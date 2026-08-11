package com.nesyou.swiftshare.ui.settings.settings

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appxup.swiftshare.ui.core.utils.EmptyWindowInsets
import com.nesyou.swiftshare.ui.navigation.SettingsScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject

@Inject
class SettingsUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is SettingsScreen -> ui<SettingsState> { state, modifier ->
            SettingsUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun SettingsUi(state: SettingsState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        contentWindowInsets = EmptyWindowInsets
    ) { padding ->

    }
}
