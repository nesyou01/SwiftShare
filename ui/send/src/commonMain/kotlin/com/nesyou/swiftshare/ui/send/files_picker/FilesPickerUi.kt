package com.nesyou.swiftshare.ui.send.files_picker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.compose.itemKey
import com.appxup.swiftshare.ui.core.components.AppButton
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.appxup.swiftshare.ui.core.components.ignoreParentPadding
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.grant_access
import com.nesyou.swiftshare.common.resources.ic_shield_check
import com.nesyou.swiftshare.common.resources.send
import com.nesyou.swiftshare.common.resources.storage_access_required
import com.nesyou.swiftshare.common.resources.storage_access_required_text
import com.nesyou.swiftshare.ui.navigation.FilesPickerScreen
import com.nesyou.swiftshare.ui.send.components.CategoryTabs
import com.nesyou.swiftshare.ui.send.components.MediaTile
import com.nesyou.swiftshare.ui.send.components.PermissionBadge
import com.nesyou.swiftshare.ui.send.components.SelectionBar
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Inject
class FilesPickerUiFactory : Ui.Factory {

    override fun create(screen: Screen, context: CircuitContext): Ui<*>? = when (screen) {
        is FilesPickerScreen -> ui<FilesPickerState> { state, modifier ->
            FilesPickerUi(
                state = state,
                modifier = modifier
            )
        }

        else -> null
    }

}

@Composable
fun FilesPickerUi(state: FilesPickerState, modifier: Modifier = Modifier) {
    val eventSink = state.eventSink
    val hazeState = rememberHazeState()
    val selectedMediaSize = state.selectedMedia.size

    Scaffold(
        modifier = modifier,
        topBar = {
            FilesPickerTopBar(
                onBackClicked = { eventSink(FilesPickerEvent.PopBackStack) }
            )
        },
        bottomBar = {
            if (state.isPermissionsGranted == true && selectedMediaSize > 0) {
                SelectionBar(
                    count = selectedMediaSize,
                    onNext = { eventSink(FilesPickerEvent.Send) },
                    totalSize = { state.selectedMedia.sumOf { it.size } },
                    hazeState = hazeState
                )
            }
        },
    ) { padding ->
        when (state.isPermissionsGranted) {
            true -> {
                FilesPickerUiPermissionsGranted(
                    padding = padding,
                    hazeState = hazeState,
                    state = state,
                    eventSink = eventSink
                )
            }

            false -> {
                FilesPickerUiPermissionsNotGranted(
                    padding = padding,
                    onGrantPermissionClicked = { eventSink(FilesPickerEvent.GrantPermissions) }
                )
            }

            else -> Unit
        }
    }
}

@Composable
private fun FilesPickerTopBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {

    TopAppBar(
        title = { Text(stringResource(Res.string.send)) },
        navigationIcon = {
            BackIconButton(
                onClick = onBackClicked
            )
        },
        modifier = modifier
    )
}


@Composable
private fun FilesPickerUiPermissionsNotGranted(
    padding: PaddingValues,
    onGrantPermissionClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(0.4F))

        PermissionBadge()

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = stringResource(Res.string.storage_access_required),
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(Res.string.storage_access_required_text),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 4.dp),
        )

        Spacer(modifier = Modifier.height(36.dp))

        AppButton(
            onClick = onGrantPermissionClicked,
            content = {
                Icon(
                    painter = painterResource(Res.drawable.ic_shield_check),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )

                Text(stringResource(Res.string.grant_access))
            }
        )

        Spacer(Modifier.weight(0.6F))
    }
}


@Composable
private fun FilesPickerUiPermissionsGranted(
    padding: PaddingValues,
    hazeState: HazeState,
    state: FilesPickerState,
    eventSink: (FilesPickerEvent) -> Unit
) {
    val data = state.media

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        contentPadding = PaddingValues(
            start = 16.dp,
            top = 16.dp,
            end = 16.dp,
            bottom = 20.dp + padding.calculateBottomPadding()
        ),
        modifier = Modifier
            .padding(top = padding.calculateTopPadding())
            .hazeSource(hazeState)
    ) {
        item(
            span = { GridItemSpan(maxLineSpan) },
            key = "TABS"
        ) {
            CategoryTabs(
                selected = state.selectedFileType,
                onSelect = { eventSink(FilesPickerEvent.ChangeFileType(it)) },
                modifier = Modifier.ignoreParentPadding(16.dp)
            )
        }

        items(
            data.itemCount,
            key = data.itemKey { it.id }
        ) { i ->
            val media = data[i]

            if (media != null) {
                MediaTile(
                    media = media,
                    isSelected = media in state.selectedMedia,
                    onToggle = { eventSink(FilesPickerEvent.ToggleMediaSelect(media)) },
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}
