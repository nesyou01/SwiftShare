package com.nesyou.swiftshare.shared.di

import android.content.Context
import androidx.room.Room
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.shared.db.AppDatabase
import com.nesyou.swiftshare.shared.db.AppDatabase.Companion.DATABASE_NAME
import me.tatarka.inject.annotations.Provides

actual interface PlatformAppComponent {


    @Singleton
    @Provides
    fun providesAppDatabase(context: Context): AppDatabase =
        Room.databaseBuilder<AppDatabase>(
            context = context,
            name = DATABASE_NAME
        )
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()

}