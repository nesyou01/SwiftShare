package com.nesyou.swiftshare.ui.send.qrscanner

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.qr_scanner
import com.nesyou.swiftshare.ui.navigation.QRScannerScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.stringResource
import org.publicvalue.multiplatform.qrcode.CameraPosition
import org.publicvalue.multiplatform.qrcode.CodeType
import org.publicvalue.multiplatform.qrcode.Scanner

@Inject
class QRScannerUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is QRScannerScreen -> ui<QRScannerState> { state, modifier ->
            QRScannerUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}


@Composable
fun QRScannerUi(
    modifier: Modifier = Modifier,
    state: QRScannerState,
) {
    val eventSink = state.eventSink

    Scaffold(
        modifier = modifier,
        topBar = {
            QRScannerTopBar(
                onBackClicked = { eventSink(QRScannerEvent.PopBackStack) },
            )
        }
    ) { padding ->
        Scanner(
            modifier = Modifier.padding(padding),
            onScanned = {
                println("UNESS ${it}")
                true
            },
            cameraPosition = CameraPosition.BACK,
            enableTorch = false,
            types = listOf(CodeType.QR)
        )
    }
}

@Composable
private fun QRScannerTopBar(
    onBackClicked: () -> Unit,
) {
    TopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.qr_scanner))
        },
    )
}
