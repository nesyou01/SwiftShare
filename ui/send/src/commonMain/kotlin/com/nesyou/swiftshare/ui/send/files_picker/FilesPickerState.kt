package com.nesyou.swiftshare.ui.send.files_picker

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.paging.compose.LazyPagingItems
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.StableMedia
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState

@Stable
data class FilesPickerState(
    val media: LazyPagingItems<StableMedia>?,
    val selectedFileType: FileType,
    val isPermissionsGranted: Boolean?,
    val selectedMedia: List<StableMedia>,
    val eventSink: (FilesPickerEvent) -> Unit,
) : CircuitUiState

@Immutable
sealed interface FilesPickerEvent : CircuitUiEvent {

    data object PopBackStack : FilesPickerEvent

    data object GrantPermissions : FilesPickerEvent
    data object Send : FilesPickerEvent

    data class ToggleMediaSelect(val media: StableMedia) : FilesPickerEvent

    data class ChangeFileType(val type: FileType) : FilesPickerEvent


}
