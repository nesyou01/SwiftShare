package com.nesyou.swiftshare.common.domain.models

data class MediaItem(
    val id: Long,
    val uri: String,
    val mediaType: FileType,
    val name: String,
    val dateAdded: Long,
    val durationMs: Long?,
    val width: Int,
    val height: Int
)
