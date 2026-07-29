package com.appxup.swiftshare.ui.core.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage

@Composable
@NonRestartableComposable
fun AsyncImage(
    model: Any?,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Crop
) =
    AsyncImage(
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale,
        model = model
    )
