package com.nesyou.swiftshare.shared.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import com.nesyou.swiftshare.data.media.local.daos.MediaDao
import com.nesyou.swiftshare.data.media.local.entities.MediaEntity

@Database(
    entities = [
        MediaEntity::class
    ],
    version = 4
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {


    abstract fun mediaDao(): MediaDao


    companion object {
        const val DATABASE_NAME = "swift_share.db"
    }

}
