package com.nesyou.swiftshare.ui.send.files_picker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.paging.compose.collectAsLazyPagingItems
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.StableMedia
import com.nesyou.swiftshare.data.media.repositories.MediaRepository
import com.nesyou.swiftshare.ui.navigation.FilesPickerScreen
import com.nesyou.swiftshare.ui.navigation.SelectReceiverScreen
import com.nesyou.swiftshare.ui.send.utils.StoragePermission
import com.slack.circuit.retained.rememberRetained
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.internal.rememberStableCoroutineScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import dev.icerock.moko.permissions.DeniedAlwaysException
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@Inject
class FilesPickerPresenter(
    @Assisted private val navigator: Navigator,
    private val mediaRepository: MediaRepository
) : Presenter<FilesPickerState> {

    @Composable
    override fun present(): FilesPickerState {
        val factory = rememberPermissionsControllerFactory()
        val permissionsController =
            remember(factory) { factory.createPermissionsController() }
        var isPermissionsGranted by rememberSaveable { mutableStateOf<Boolean?>(null) }
        val scope = rememberStableCoroutineScope()
        var selectedFileType by rememberRetained { mutableStateOf(FileType.ALL) }
        val media =
            remember(selectedFileType, isPermissionsGranted) {
                if (isPermissionsGranted == true)
                    mediaRepository.getMediaByType(selectedFileType)
                else
                    null
            }?.collectAsLazyPagingItems()
        val selectedMedia = rememberRetained { mutableStateListOf<StableMedia>() }

        BindEffect(permissionsController)

        LifecycleResumeEffect(Unit) {
            scope.launch {
                isPermissionsGranted = permissionsController.isPermissionGranted(StoragePermission)
            }
            onPauseOrDispose { }
        }

        return FilesPickerState(
            isPermissionsGranted = isPermissionsGranted,
            selectedFileType = selectedFileType,
            selectedMedia = selectedMedia,
            media = media
        ) { event ->
            when (event) {
                FilesPickerEvent.PopBackStack -> navigator.pop()
                is FilesPickerEvent.ChangeFileType -> selectedFileType = event.type

                FilesPickerEvent.GrantPermissions -> scope.launch {
                    isPermissionsGranted = try {
                        permissionsController.providePermission(StoragePermission)
                        true
                    } catch (e: Exception) {
                        if (e is DeniedAlwaysException)
                            permissionsController.openAppSettings()
                        false
                    }
                }

                is FilesPickerEvent.ToggleMediaSelect -> {
                    val index = selectedMedia.indexOfFirst { it.id == event.media.id }

                    if (index == -1)
                        selectedMedia.add(event.media)
                    else
                        selectedMedia.removeAt(index)
                }

                FilesPickerEvent.Send -> {
                    val ids = selectedMedia.map { it.id }
                    navigator.goTo(SelectReceiverScreen(ids))
                }
            }
        }
    }
}


@Inject
class FilesPickerPresenterFactory(
    private val mainPresenter: (Navigator) -> FilesPickerPresenter,
) : Presenter.Factory {

    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is FilesPickerScreen -> mainPresenter(navigator)
        else -> null
    }

}
