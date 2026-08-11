package com.nesyou.swiftshare.ui.send.qrscanner

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.nesyou.swiftshare.data.connection.contants.QRConstants
import com.nesyou.swiftshare.ui.navigation.QRScannerScreen
import com.nesyou.swiftshare.ui.navigation.results.QRScreenPopResult
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.internal.rememberStableCoroutineScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import dev.icerock.moko.permissions.DeniedAlwaysException
import dev.icerock.moko.permissions.camera.CameraPermission
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class QRScannerPresenter(
    @Assisted private val navigator: Navigator,
) : Presenter<QRScannerState> {

    @Composable
    override fun present(): QRScannerState {
        val factory = rememberPermissionsControllerFactory()
        val permissionsController =
            remember(factory) { factory.createPermissionsController() }
        val scope = rememberStableCoroutineScope()
        var isPermissionsGranted by remember { mutableStateOf<Boolean?>(null) }
        var disableScan by remember { mutableStateOf(false) }

        BindEffect(permissionsController)

        LifecycleResumeEffect(Unit) {
            scope.launch {
                isPermissionsGranted = permissionsController.isPermissionGranted(CameraPermission)
            }
            onPauseOrDispose { }
        }

        return QRScannerState(
            isPermissionsGranted = isPermissionsGranted,
            disableScan = disableScan
        ) { event ->
            when (event) {
                QRScannerEvent.PopBackStack -> navigator.pop()

                QRScannerEvent.GrantPermission -> {
                    scope.launch {
                        try {
                            permissionsController.providePermission(CameraPermission)
                            isPermissionsGranted = true
                        } catch (e: Exception) {
                            if (e is DeniedAlwaysException)
                                permissionsController.openAppSettings()
                        }
                    }
                }

                is QRScannerEvent.QRDataScanned -> {
                    if (event.data.startsWith(QRConstants.APP_PREFIX)) {
                        disableScan = true
                        navigator.pop(QRScreenPopResult(data = event.data))
                    }
                }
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
