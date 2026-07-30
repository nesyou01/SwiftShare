package com.nesyou.swiftshare.ui.send.active_transfer

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class ActiveTransferState(
    val eventSink: (ActiveTransferEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface ActiveTransferEvent : CircuitUiEvent {

    data object PopBackStack : ActiveTransferEvent

}
