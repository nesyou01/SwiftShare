package com.nesyou.swiftshare.data.media.providers

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.MediaItem
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformMediaProvider(
    private val context: Context
) : MediaProvider {

    override suspend fun getMediaByType(fileType: FileType): List<MediaItem> {
        val items = mutableListOf<MediaItem>()
        val selection = fileType.toSelection()
        val selectionArgs = fileType.toSelectionArgs()
        val sortOrder = "${MediaStore.Files.FileColumns.DATE_ADDED} DESC"

        context.contentResolver.query(
            collection,
            projection,
            selection,
            selectionArgs,
            sortOrder
        )?.use { cursor ->
            val idCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns._ID)
            val typeCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.MEDIA_TYPE)
            val nameCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.DISPLAY_NAME)
            val dateCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.DATE_ADDED)
            val durCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.DURATION)
            val wCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.WIDTH)
            val hCol = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.HEIGHT)
            val hSize = cursor.getColumnIndexOrThrow(MediaStore.Files.FileColumns.SIZE)

            while (cursor.moveToNext()) {
                val id = cursor.getLong(idCol)
                val mediaType = cursor.getInt(typeCol)
                val isVideo = mediaType == MediaStore.Files.FileColumns.MEDIA_TYPE_VIDEO

                val contentUri = if (isVideo)
                    MediaStore.Video.Media.EXTERNAL_CONTENT_URI
                else
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI

                val uri = ContentUris.withAppendedId(contentUri, id)

                items += MediaItem(
                    id = id,
                    uri = uri.toString(),
                    mediaType = mediaType.toFileType(),
                    name = cursor.getString(nameCol) ?: "",
                    dateAdded = cursor.getLong(dateCol),
                    durationMs = cursor.getLong(durCol),
                    width = cursor.getInt(wCol),
                    height = cursor.getInt(hCol),
                    size = cursor.getLong(hSize)
                )
            }
        }

        return items
    }


    private fun Int.toFileType() =
        when(this) {
            MediaStore.Files.FileColumns.MEDIA_TYPE_VIDEO -> FileType.VIDEOS
            MediaStore.Files.FileColumns.MEDIA_TYPE_IMAGE -> FileType.PHOTOS
            MediaStore.Files.FileColumns.MEDIA_TYPE_AUDIO -> FileType.AUDIO
            else -> error("Unknown file type $this")
        }

    private fun FileType.toSelection(): String = when (this) {
        FileType.ALL -> return ""
        else -> "${MediaStore.Files.FileColumns.MEDIA_TYPE} = ?"
    }

    private fun FileType.toSelectionArgs(): Array<String> {
        val item = when (this) {
            FileType.ALL -> return emptyArray()
            FileType.PHOTOS -> MediaStore.Files.FileColumns.MEDIA_TYPE_IMAGE.toString()
            FileType.VIDEOS -> MediaStore.Files.FileColumns.MEDIA_TYPE_VIDEO.toString()
            FileType.AUDIO -> MediaStore.Files.FileColumns.MEDIA_TYPE_AUDIO.toString()
        }

        return arrayOf(item)
    }


    private companion object {
        val collection: Uri = MediaStore.Files.getContentUri("external")
        val projection = arrayOf(
            MediaStore.Files.FileColumns._ID,
            MediaStore.Files.FileColumns.MEDIA_TYPE,
            MediaStore.Files.FileColumns.DISPLAY_NAME,
            MediaStore.Files.FileColumns.DATE_ADDED,
            MediaStore.Files.FileColumns.DURATION,
            MediaStore.Files.FileColumns.WIDTH,
            MediaStore.Files.FileColumns.HEIGHT,
            MediaStore.Files.FileColumns.SIZE,
        )
    }
}