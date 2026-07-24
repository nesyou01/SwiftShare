package com.nesyou.swiftshare.ui.home.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.nesyou.swiftshare.ui.navigation.MainScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject

@Inject
class MainUiFactory : Ui.Factory {
    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is MainScreen -> ui<MainState> { state, modifier ->
            MainUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }
}

@Composable
fun MainUi(state: MainState, modifier: Modifier = Modifier) {

    Scaffold(
        modifier = modifier,
    ) { padding ->

        Column(
            modifier = Modifier.padding(padding)
        ) {
            Text("Main")
        }

    }

}
