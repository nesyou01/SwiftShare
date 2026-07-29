package com.nesyou.swiftshare.shared.utils

import coil3.map.Mapper
import coil3.request.Options
import com.nesyou.swiftshare.data.media.constants.MediaConstants
import com.nesyou.swiftshare.shared.models.PHAssetImageData

class PHAssetStringMapper : Mapper<String, PHAssetImageData> {

    override fun map(data: String, options: Options): PHAssetImageData? {
        return if (data.startsWith(MediaConstants.PHASSEt_PREFIX))
            PHAssetImageData(data.removePrefix(MediaConstants.PHASSEt_PREFIX))
        else null
    }

}
