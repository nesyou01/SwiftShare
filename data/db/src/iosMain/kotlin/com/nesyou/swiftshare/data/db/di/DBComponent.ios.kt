package com.nesyou.swiftshare.data.db.di

import androidx.room.Room
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.db.AppDatabase
import com.nesyou.swiftshare.data.db.AppDatabase.Companion.DATABASE_NAME
import com.nesyou.swiftshare.data.db.utils.documentDirectory
import me.tatarka.inject.annotations.Provides

actual interface DBComponent {


    @Singleton
    @Provides
    fun provideAppDatabase(): AppDatabase {
        val dbFilePath = documentDirectory() + "/" + DATABASE_NAME
        return Room.databaseBuilder<AppDatabase>(
            name = dbFilePath,
        ).build()
    }


}