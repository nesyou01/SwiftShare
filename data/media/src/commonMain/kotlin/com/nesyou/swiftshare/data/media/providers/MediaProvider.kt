package com.nesyou.swiftshare.data.media.providers

import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.MediaItem

interface MediaProvider {


    suspend fun getMediaByType(fileType: FileType): List<MediaItem>


}