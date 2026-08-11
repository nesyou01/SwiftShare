package com.nesyou.swiftshare.ui.settings.settings

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class SettingsState(
    val eventSink: (SettingsEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface SettingsEvent : CircuitUiEvent {


}
