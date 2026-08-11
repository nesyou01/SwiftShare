package com.nesyou.swiftshare.ui.send.qrscanner

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class QRScannerState(
    val isPermissionsGranted: Boolean?,
    val disableScan: Boolean,
    val eventSink: (QRScannerEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface QRScannerEvent : CircuitUiEvent {

    data object PopBackStack : QRScannerEvent

    data object GrantPermission : QRScannerEvent

    data class QRDataScanned(val data: String) : QRScannerEvent

}
