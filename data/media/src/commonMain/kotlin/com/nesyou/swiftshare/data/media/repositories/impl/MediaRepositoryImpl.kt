package com.nesyou.swiftshare.data.media.repositories.impl

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.data.media.local.daos.MediaDao
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity
import com.nesyou.swiftshare.data.media.local.mediators.MediaRemoteMediator
import com.nesyou.swiftshare.data.media.repositories.MediaRepository
import kotlinx.coroutines.flow.Flow
import me.tatarka.inject.annotations.Inject

@Inject
class MediaRepositoryImpl(
    private val mediaDao: MediaDao,
    private val mediaRemoteMediator: (FileType) -> MediaRemoteMediator
) : MediaRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getMediaByType(type: FileType): Flow<PagingData<MediaEntity>> =
        Pager(
            pagingSourceFactory = {
                if (type == FileType.ALL)
                    mediaDao.getAllPagingSource()
                else
                    mediaDao.getByTypePagingSource(type)
            },
            remoteMediator = mediaRemoteMediator(type),
            config = PagingConfig(24)
        ).flow


}