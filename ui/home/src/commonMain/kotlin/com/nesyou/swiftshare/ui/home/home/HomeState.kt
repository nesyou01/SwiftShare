package com.nesyou.swiftshare.ui.home.home

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class HomeState(
    val wifiSSID: String?,
    val eventSink: (HomeEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface HomeEvent : CircuitUiEvent {

    data object SendFiles : HomeEvent
    data object ReceiveFiles : HomeEvent

}
