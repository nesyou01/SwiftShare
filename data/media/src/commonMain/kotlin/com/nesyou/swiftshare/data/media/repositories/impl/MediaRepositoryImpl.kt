package com.nesyou.swiftshare.data.media.repositories.impl

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.common.domain.models.StableMedia
import com.nesyou.swiftshare.data.media.local.daos.MediaDao
import com.nesyou.swiftshare.data.media.local.mediators.MediaRemoteMediator
import com.nesyou.swiftshare.data.media.mappers.toStableMedia
import com.nesyou.swiftshare.data.media.repositories.MediaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.tatarka.inject.annotations.Inject

@Inject
class MediaRepositoryImpl(
    private val mediaDao: MediaDao,
    private val mediaRemoteMediator: (FileType) -> MediaRemoteMediator
) : MediaRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getMediaByType(type: FileType): Flow<PagingData<StableMedia>> =
        Pager(
            pagingSourceFactory = {
                if (type == FileType.ALL)
                    mediaDao.getAllPagingSource()
                else
                    mediaDao.getByTypePagingSource(type)
            },
            remoteMediator = mediaRemoteMediator(type),
            config = PagingConfig(24)
        ).flow.map { it.map { item -> item.toStableMedia() } }


}