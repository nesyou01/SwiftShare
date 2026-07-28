package com.nesyou.swiftshare.data.media.local.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity

@Dao
interface MediaDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrReplace(entity: MediaEntity)


}
