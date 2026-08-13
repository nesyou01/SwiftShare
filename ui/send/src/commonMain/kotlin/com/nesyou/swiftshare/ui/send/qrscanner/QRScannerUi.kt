package com.nesyou.swiftshare.ui.send.qrscanner

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.appxup.swiftshare.ui.core.components.GrantPermission
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.camera_access_required
import com.nesyou.swiftshare.common.resources.camera_access_required_text
import com.nesyou.swiftshare.common.resources.ic_camera_capture
import com.nesyou.swiftshare.common.resources.qr_scanner
import com.nesyou.swiftshare.lib.scanner.QRScanner
import com.nesyou.swiftshare.ui.navigation.QRScannerScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.stringResource
import org.publicvalue.multiplatform.qrcode.CameraPosition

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


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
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
        },
        contentWindowInsets = WindowInsets.statusBars
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (state.isPermissionsGranted == true) {
                CircularWavyProgressIndicator()

                QRScanner(
                    onScanned = {
                        eventSink(QRScannerEvent.QRDataScanned(it))
                        state.disableScan
                    },
                    cameraPosition = CameraPosition.BACK,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                )
            } else {
                GrantPermission(
                    onGrantPermissionClicked = { eventSink(QRScannerEvent.GrantPermission) },
                    text = stringResource(Res.string.camera_access_required_text),
                    title = stringResource(Res.string.camera_access_required),
                    icon = Res.drawable.ic_camera_capture,
                    modifier = Modifier.padding(horizontal = 20.0.dp)
                )
            }
        }
    }
}

@Composable
private fun QRScannerTopBar(
    onBackClicked: () -> Unit,
) {
    CenterAlignedTopAppBar(
        navigationIcon = {
            BackIconButton(onClick = onBackClicked)
        },
        title = {
            Text(stringResource(Res.string.qr_scanner))
        },
    )
}
