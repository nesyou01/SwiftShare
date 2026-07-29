package com.nesyou.swiftshare.data.media.local.daos

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nesyou.swiftshare.common.domain.models.FileType
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity

@Dao
interface MediaDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrReplace(entity: MediaEntity)


    @Query("SELECT * FROM media WHERE mediaType = :type ORDER BY dateAdded DESC")
    fun getByTypePagingSource(type: FileType): PagingSource<Int, MediaEntity>


    @Query("SELECT * FROM media ORDER BY dateAdded DESC")
    fun getAllPagingSource(): PagingSource<Int, MediaEntity>


}
