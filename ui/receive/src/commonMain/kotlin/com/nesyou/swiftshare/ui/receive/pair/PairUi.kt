package com.nesyou.swiftshare.ui.receive.pair

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.connect
import com.nesyou.swiftshare.ui.navigation.PairScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.stringResource

@Inject
class PairUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is PairScreen -> ui<PairState> { state, modifier ->
            PairUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun PairUi(state: PairState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        topBar = {
            PairTopBar(
                onBackClicked = { eventSink(PairEvent.PopBackStack) }
            )
        }
    ) { padding ->

    }
}

@Composable
private fun PairTopBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {
    TopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.connect))
        },
        modifier = modifier
    )
}


