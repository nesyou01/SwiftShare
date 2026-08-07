package com.nesyou.swiftshare.ui.send.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.all
import com.nesyou.swiftshare.common.resources.music
import com.nesyou.swiftshare.common.resources.photos
import com.nesyou.swiftshare.common.resources.videos
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun CategoryTabs(
    modifier: Modifier,
    selected: FileType,
    onSelect: (FileType) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 14.dp)
    ) {
        FILE_TYPES.forEach {
            val isSelected = it == selected

            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = if (isSelected) MaterialTheme.colorScheme.surfaceDim else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (isSelected) MaterialTheme.colorScheme.inverseOnSurface else MaterialTheme.colorScheme.onSurface,
                onClick = { onSelect(it) },
            ) {
                Text(
                    text = it.label(),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier
                        .widthIn(min = 60.dp)
                        .padding(horizontal = 24.dp, vertical = 8.dp),
                )
            }
        }
    }
}


@Composable
private fun FileType.label(): String {
    val r = when (this) {
        FileType.ALL -> Res.string.all
        FileType.PHOTOS -> Res.string.photos
        FileType.VIDEOS -> Res.string.videos
        FileType.AUDIO -> Res.string.music
    }

    return stringResource(r)
}


private val FILE_TYPES = persistentListOf(
    FileType.ALL,
    FileType.PHOTOS,
    FileType.VIDEOS,
    FileType.AUDIO,
)
