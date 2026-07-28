package com.nesyou.swiftshare.ui.filepicker

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.AppButton
import com.appxup.swiftshare.ui.core.components.AppCheckBox
import com.appxup.swiftshare.ui.core.components.BackIconButton
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.files_picker
import com.nesyou.swiftshare.common.resources.grant_access
import com.nesyou.swiftshare.common.resources.ic_arrow_next
import com.nesyou.swiftshare.common.resources.ic_network
import com.nesyou.swiftshare.common.resources.ic_shield_check
import com.nesyou.swiftshare.common.resources.next
import com.nesyou.swiftshare.common.resources.storage_access_required
import com.nesyou.swiftshare.common.resources.storage_access_required_text
import com.nesyou.swiftshare.ui.filepicker.components.PermissionBadge
import com.nesyou.swiftshare.ui.navigation.FilesPickerScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.ui.Ui
import com.slack.circuit.runtime.ui.ui
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.blurEffect
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import me.tatarka.inject.annotations.Inject
import org.jetbrains.compose.resources.DrawableResource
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

    Scaffold(
        modifier = modifier,
        topBar = {
            FilesPickerTopBar(
                onBackClicked = { eventSink(FilesPickerEvent.PopBackStack) }
            )
        },
        bottomBar = {
            if (state.isPermissionsGranted == true) {
                SelectionBar(
                    count = 3,
                    onNext = {},
                    totalSizeLabel = "9.9",
                    hazeState = hazeState
                )
            }
        },
    ) { padding ->
        when (state.isPermissionsGranted) {
            true -> {
                FilesPickerUiPermissionsGranted(
                    padding = padding,
                    hazeState = hazeState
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
        title = { Text(stringResource(Res.string.files_picker)) },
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
    hazeState: HazeState
) {
    val visibleFiles = sampleFiles()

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
            span = { GridItemSpan(maxLineSpan) }
        ) {
            CategoryTabs(
                selected = FileCategory.ALL,
                onSelect = { }
            )
        }

        items(visibleFiles) { file ->
            FileTile(
                file = file,
                isSelected = false,
                onToggle = {

                }
            )
        }
    }
}


enum class FileCategory { ALL, PHOTOS, VIDEOS, MUSIC }

data class PickerFile(
    val name: String,
    val sizeLabel: String,
    val category: FileCategory,
    val thumbnail: Painter? = null,
    val placeholderIcon: DrawableResource = Res.drawable.ic_network,
    val selected: Boolean = false,
)

private fun sampleFiles() = listOf(
    PickerFile(
        name = "city_skyline_2049.j...",
        sizeLabel = "4.2 MB",
        category = FileCategory.PHOTOS,
        selected = true
    ),
    PickerFile(
        name = "Project_Nexus_v2.p...",
        sizeLabel = "12.8 MB",
        category = FileCategory.ALL,
        placeholderIcon = Res.drawable.ic_network
    ),
    PickerFile(
        name = "data_visualization_...",
        sizeLabel = "2.1 MB",
        category = FileCategory.PHOTOS,
        selected = true
    ),
    PickerFile(
        name = "Product_Demo.mp4",
        sizeLabel = "145.3 MB",
        category = FileCategory.VIDEOS,
        placeholderIcon = Res.drawable.ic_network
    ),
    PickerFile(
        name = "Ambient_Focus.mp3",
        sizeLabel = "8.4 MB",
        category = FileCategory.MUSIC,
        placeholderIcon = Res.drawable.ic_network
    ),
    PickerFile(name = "structure_ref.jpg", sizeLabel = "3.7 MB", category = FileCategory.PHOTOS),
)


@Composable
private fun CategoryTabs(
    selected: FileCategory,
    onSelect: (FileCategory) -> Unit
) {
    val tabs = listOf(
        FileCategory.ALL to "All",
        FileCategory.PHOTOS to "Photos",
        FileCategory.VIDEOS to "Videos",
        FileCategory.MUSIC to "Music",
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
    ) {
        tabs.forEach { (category, label) ->
            val isSelected = category == selected

            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = if (isSelected) MaterialTheme.colorScheme.surfaceDim else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (isSelected) MaterialTheme.colorScheme.inverseOnSurface else MaterialTheme.colorScheme.onSurface,
                onClick = { onSelect(category) },
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier
                        .widthIn(min = 60.dp)
                        .padding(horizontal = 24.dp, vertical = 8.dp),
                )
            }
        }
    }
}

@Composable
private fun FileTile(
    file: PickerFile,
    isSelected: Boolean,
    onToggle: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.8f),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(
            2.dp,
            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        onClick = onToggle,
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F)
            ) {
                if (file.thumbnail != null) {
                    Image(
                        painter = file.thumbnail,
                        contentDescription = file.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 9.dp, top = 9.dp, end = 9.dp)
                            .background(
                                MaterialTheme.colorScheme.surfaceTint,
                                MaterialTheme.shapes.medium
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            painter = painterResource(file.placeholderIcon),
                            contentDescription = file.name,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(36.dp),
                        )
                    }
                }

                AppCheckBox(
                    modifier = Modifier
                        .padding(20.dp)
                        .align(Alignment.TopEnd),
                    isSelected = false
                )
            }

            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = file.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                )
                Text(
                    text = file.sizeLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun SelectionBar(
    count: Int,
    totalSizeLabel: String,
    onNext: () -> Unit,
    hazeState: HazeState,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest,
) {
    Surface(
        color = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .navigationBarsPadding()
            .fillMaxWidth()
            .padding(start = 25.dp, end = 25.dp, bottom = 10.dp)
            .clip(MaterialTheme.shapes.large)
            .hazeEffect(state = hazeState) {
                blurEffect {
                    blurRadius = 24.0.dp
                    colorEffects = listOf(
                        HazeColorEffect.tint(containerColor.copy(0.8F))
                    )
                }
            },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    text = "$count files selected",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = "$totalSizeLabel total size",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Button(
                onClick = onNext,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                ),
                shape = MaterialTheme.shapes.medium,
                contentPadding = PaddingValues(horizontal = 30.dp, vertical = 13.dp)
            ) {
                Text(
                    text = stringResource(Res.string.next),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.width(8.dp))

                Icon(
                    painter = painterResource(Res.drawable.ic_arrow_next),
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                )
            }
        }
    }
}
