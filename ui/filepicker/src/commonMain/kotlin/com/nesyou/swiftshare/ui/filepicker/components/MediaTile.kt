package com.nesyou.swiftshare.ui.filepicker.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.appxup.swiftshare.ui.core.components.AppCheckBox
import com.appxup.swiftshare.ui.core.components.AsyncImage
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.ic_audio
import com.nesyou.swiftshare.common.resources.ic_document
import com.nesyou.swiftshare.common.resources.ic_image
import com.nesyou.swiftshare.common.resources.ic_video
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity
import org.jetbrains.compose.resources.painterResource


@Composable
internal fun MediaTile(
    modifier: Modifier = Modifier,
    media: MediaEntity,
    isSelected: Boolean,
    onToggle: () -> Unit,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.75f),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(
            2.dp,
            if (isSelected) MaterialTheme.colorScheme.surfaceDim else MaterialTheme.colorScheme.outlineVariant
        ),
        onClick = onToggle,
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F)
                    .padding(start = 9.dp, top = 9.dp, end = 9.dp)
                    .clip(MaterialTheme.shapes.medium)
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surfaceTint),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painter = painterResource(media.mediaType.icon()),
                        contentDescription = media.name,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(40.dp),
                    )
                }

                AsyncImage(
                    model = media.uri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                )

                AppCheckBox(
                    modifier = Modifier
                        .padding(10.dp)
                        .align(Alignment.TopEnd),
                    isSelected = isSelected
                )
            }

            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = media.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.MiddleEllipsis
                )

                Text(
                    text = media.formattedSize,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Stable
private fun FileType.icon() = when (this) {
    FileType.PHOTOS -> Res.drawable.ic_image
    FileType.VIDEOS -> Res.drawable.ic_video
    FileType.AUDIO -> Res.drawable.ic_audio
    else -> Res.drawable.ic_document
}

