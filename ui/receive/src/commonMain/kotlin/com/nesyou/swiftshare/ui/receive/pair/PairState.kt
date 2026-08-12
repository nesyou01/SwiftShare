package com.nesyou.swiftshare.ui.receive.pair

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class PairState(
    val qrData: String?,
    val wifiSSID: String?,
    val code: String?,
    val eventSink: (PairEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface PairEvent : CircuitUiEvent {

    data object PopBackStack : PairEvent

}
