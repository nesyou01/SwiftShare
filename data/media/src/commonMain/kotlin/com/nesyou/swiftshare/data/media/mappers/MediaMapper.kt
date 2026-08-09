package com.nesyou.swiftshare.data.media.mappers

import com.nesyou.swiftshare.common.domain.models.Media
import com.nesyou.swiftshare.common.domain.models.StableMedia
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity

fun Media.toMediaEntity(): MediaEntity =
    MediaEntity(
        id = id,
        uri = uri,
        mediaType = mediaType,
        name = name,
        dateAdded = dateAdded,
        durationMs = durationMs,
        width = width,
        height = height,
        size = size,
        formattedSize = formattedSize
    )


fun MediaEntity.toStableMedia() : StableMedia =
    StableMedia(
        id = id,
        uri = uri,
        mediaType = mediaType,
        name = name,
        dateAdded = dateAdded,
        durationMs = durationMs,
        width = width,
        height = height,
        size = size,
        formattedSize = formattedSize
    )