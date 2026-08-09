package com.nesyou.swiftshare.common.domain.models

data class StableMedia(
    override val id: Long,
    override val uri: String,
    override val mediaType: FileType,
    override val name: String,
    override val dateAdded: Long,
    override val durationMs: Long?,
    override val width: Int,
    override val height: Int,
    override val size: Long,
    override val formattedSize: String
): Media
