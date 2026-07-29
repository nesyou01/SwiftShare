package com.nesyou.swiftshare.shared.utils

import coil3.ImageLoader
import coil3.decode.DataSource
import coil3.decode.ImageSource
import coil3.fetch.FetchResult
import coil3.fetch.Fetcher
import coil3.fetch.SourceFetchResult
import coil3.request.Options
import coil3.size.isOriginal
import coil3.size.pxOrElse
import com.nesyou.swiftshare.shared.models.PHAssetImageData
import io.github.vinceglb.filekit.utils.toByteArray
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.suspendCancellableCoroutine
import okio.Buffer
import platform.CoreGraphics.CGSizeMake
import platform.Photos.PHAsset
import platform.Photos.PHImageContentModeAspectFill
import platform.Photos.PHImageManager
import platform.Photos.PHImageRequestOptions
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import kotlin.coroutines.resume

class PHAssetFetcher(
    private val data: PHAssetImageData,
    private val options: Options
) : Fetcher {

    override suspend fun fetch(): FetchResult? {
        val asset = fetchAsset(data.localIdentifier) ?: return null

        val image = requestImage(asset) ?: return null
        val jpegData = UIImageJPEGRepresentation(image, 0.9) ?: return null

        val bytes = jpegData.toByteArray()
        val buffer = Buffer().apply { write(bytes) }

        return SourceFetchResult(
            source = ImageSource(buffer, options.fileSystem),
            mimeType = "image/jpeg",
            dataSource = DataSource.DISK
        )
    }

    private fun fetchAsset(localIdentifier: String): PHAsset? {
        val result = PHAsset.fetchAssetsWithLocalIdentifiers(listOf(localIdentifier), null)
        return result.firstObject as? PHAsset
    }

    @OptIn(ExperimentalForeignApi::class)
    private suspend fun requestImage(asset: PHAsset): UIImage? =
        suspendCancellableCoroutine { cont ->
            val size = if (options.size.isOriginal) {
                CGSizeMake(
                    asset.pixelWidth.toDouble(),
                    asset.pixelHeight.toDouble()
                )
            } else {
                CGSizeMake(
                    options.size.width.pxOrElse { 0 }.toDouble(),
                    options.size.height.pxOrElse { 0 }.toDouble()
                )
            }

            val requestOptions = PHImageRequestOptions()

            PHImageManager.defaultManager().requestImageForAsset(
                asset = asset,
                targetSize = size,
                contentMode = PHImageContentModeAspectFill,
                options = requestOptions
            ) { image, _ ->
                cont.resume(image)
            }
        }

    class Factory : Fetcher.Factory<PHAssetImageData> {
        override fun create(
            data: PHAssetImageData,
            options: Options,
            imageLoader: ImageLoader
        ): Fetcher = PHAssetFetcher(data, options)
    }
}