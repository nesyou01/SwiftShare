package com.nesyou.swiftshare.ui.home.main

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.foundation.NavEvent
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class MainState(
    val selectedIndex: Int,
    val wifiSSID: String?,
    val eventSink: (MainEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface MainEvent : CircuitUiEvent {


    data class ChangeNavIndex(val index: Int) : MainEvent
    data class NestedNav(val nestedEvent: NavEvent) : MainEvent

}
