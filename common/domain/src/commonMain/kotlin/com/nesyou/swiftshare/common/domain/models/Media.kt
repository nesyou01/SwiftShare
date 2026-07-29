package com.nesyou.swiftshare.common.domain.models

interface Media {

    val id: Long
    val uri: String
    val mediaType: FileType
    val name: String
    val dateAdded: Long
    val durationMs: Long?
    val width: Int
    val height: Int

    val size: Long

    val formattedSize: String

}