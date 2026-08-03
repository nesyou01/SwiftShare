package com.nesyou.swiftshare.ui.send.select_receiver

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.nesyou.swiftshare.common.domain.models.Device
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class SelectReceiverState(
    val devices: List<Device>,
    val eventSink: (SelectReceiverEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface SelectReceiverEvent : CircuitUiEvent {

    data object PopBackStack : SelectReceiverEvent

    data object ScanQRCode : SelectReceiverEvent

    data class Send(val to: Device) : SelectReceiverEvent

}
