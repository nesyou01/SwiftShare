package com.nesyou.swiftshare.data.media.providers

import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.MediaItem
import kotlinx.cinterop.ExperimentalForeignApi
import me.tatarka.inject.annotations.Inject
import platform.Foundation.NSSortDescriptor
import platform.Foundation.timeIntervalSince1970
import platform.Photos.PHAsset
import platform.Photos.PHAssetMediaType
import platform.Photos.PHAssetMediaTypeAudio
import platform.Photos.PHAssetMediaTypeImage
import platform.Photos.PHAssetMediaTypeVideo
import platform.Photos.PHFetchOptions

@Inject
@OptIn(ExperimentalForeignApi::class)
class PlatformMediaProvider : MediaProvider {

    override suspend fun getMediaByType(fileType: FileType): List<MediaItem> {
        val options = PHFetchOptions().apply {
            sortDescriptors = listOf(
                NSSortDescriptor(key = "creationDate", ascending = false)
            )
        }

        val fetchResult = fileType.toPHAssetMediaType()?.let { mediaType ->
            PHAsset.fetchAssetsWithMediaType(mediaType = mediaType, options = options)
        } ?: PHAsset.fetchAssetsWithOptions(options)

        val items = mutableListOf<MediaItem>()
        fetchResult.enumerateObjectsUsingBlock { asset, _, _ ->
            (asset as? PHAsset)?.let { items += it.toMediaItem() }
        }
        return items
    }

    private fun FileType.toPHAssetMediaType(): PHAssetMediaType? = when (this) {
        FileType.ALL -> null
        FileType.PHOTOS -> PHAssetMediaTypeImage
        FileType.VIDEOS -> PHAssetMediaTypeVideo
        FileType.Audio -> PHAssetMediaTypeAudio
    }

    private fun PHAsset.toMediaItem(): MediaItem {
        val type = when (mediaType) {
            PHAssetMediaTypeVideo -> FileType.VIDEOS
            PHAssetMediaTypeAudio -> FileType.Audio
            else -> FileType.PHOTOS
        }
        return MediaItem(
            id = localIdentifier.hashCode().toLong(),
            uri = localIdentifier,
            mediaType = type,
            name = "",
            dateAdded = creationDate?.timeIntervalSince1970?.toLong() ?: 0L,
            durationMs = (duration * 1000).toLong(),
            width = pixelWidth.toInt(),
            height = pixelHeight.toInt()
        )
    }

}