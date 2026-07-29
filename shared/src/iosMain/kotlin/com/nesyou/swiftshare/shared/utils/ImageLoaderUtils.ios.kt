package com.nesyou.swiftshare.shared.utils

import coil3.ImageLoader

actual fun ImageLoader.Builder.platformImageLoaderConfig() {
    components {
        add(PHAssetStringMapper())
        add(PHAssetFetcher.Factory())
    }
}