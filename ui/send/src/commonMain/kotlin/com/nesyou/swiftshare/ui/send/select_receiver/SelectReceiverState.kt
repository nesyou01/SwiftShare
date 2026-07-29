package com.nesyou.swiftshare.ui.send.select_receiver

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class SelectReceiverState(
    val eventSink: (SelectReceiverEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface SelectReceiverEvent : CircuitUiEvent {

    data object PopBackStack : SelectReceiverEvent

}
