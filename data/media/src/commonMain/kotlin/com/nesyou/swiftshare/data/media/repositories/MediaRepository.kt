package com.nesyou.swiftshare.data.media.repositories

import androidx.paging.PagingData
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity
import kotlinx.coroutines.flow.Flow

interface MediaRepository {


    fun getMediaByType(type: FileType): Flow<PagingData<MediaEntity>>

}