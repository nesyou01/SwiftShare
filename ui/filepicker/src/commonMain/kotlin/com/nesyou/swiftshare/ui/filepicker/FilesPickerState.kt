package com.nesyou.swiftshare.ui.filepicker

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class FilesPickerState(
    val eventSink: (FilesPickerEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface FilesPickerEvent : CircuitUiEvent {

    data object PopBackStack : FilesPickerEvent

}
