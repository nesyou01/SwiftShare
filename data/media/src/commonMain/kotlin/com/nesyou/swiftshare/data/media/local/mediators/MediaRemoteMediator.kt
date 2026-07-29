package com.nesyou.swiftshare.data.media.local.mediators

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.utils.AppLogger
import com.nesyou.swiftshare.data.media.local.daos.MediaDao
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity
import com.nesyou.swiftshare.data.media.mappers.toMediaEntity
import com.nesyou.swiftshare.data.media.providers.MediaProvider
import kotlinx.coroutines.withContext
import me.tatarka.inject.annotations.Assisted
import me.tatarka.inject.annotations.Inject

@OptIn(ExperimentalPagingApi::class)
@Inject
class MediaRemoteMediator(
    @Assisted private val type: FileType,
    private val mediaProvider: MediaProvider,
    private val mediaDao: MediaDao,
    private val appDispatchers: AppDispatchers
) : RemoteMediator<Int, MediaEntity>() {


    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, MediaEntity>
    ): MediatorResult = withContext(appDispatchers.io) {
        try {
            val data = mediaProvider.getMediaByType(type)

            for (item in data) {
                val entity = item.toMediaEntity()

                mediaDao.insertOrReplace(entity)
            }

            MediatorResult.Success(true)
        } catch (e: Exception) {
            AppLogger.e(e, "MediaRemoteMediator")
            MediatorResult.Error(e)
        }
    }


}