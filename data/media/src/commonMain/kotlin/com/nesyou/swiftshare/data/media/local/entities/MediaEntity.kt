package com.nesyou.swiftshare.data.media.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.Media

@Entity(
    tableName = "media",
    indices = [
        Index(value = ["mediaType"])
    ]
)
data class MediaEntity(
    @PrimaryKey override val id: Long,
    override val uri: String,
    override val mediaType: FileType,
    override val name: String,
    override val dateAdded: Long,
    override val durationMs: Long?,
    override val width: Int,
    override val height: Int,
    override val size: Long,
    override val formattedSize: String
) : Media