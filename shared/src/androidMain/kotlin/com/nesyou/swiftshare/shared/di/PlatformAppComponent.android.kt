package com.nesyou.swiftshare.shared.di

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import coil3.PlatformContext
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.shared.db.AppDatabase
import com.nesyou.swiftshare.shared.db.AppDatabase.Companion.DATABASE_NAME
import me.tatarka.inject.annotations.Provides

actual interface PlatformAppComponent {

    @Singleton
    @Provides
    fun providesPlatformContext(context: Context): PlatformContext = context

    @Singleton
    @Provides
    fun providesAppDatabase(context: Context, appDispatchers: AppDispatchers): AppDatabase =
        Room.databaseBuilder<AppDatabase>(
            context = context,
            name = DATABASE_NAME
        )
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(appDispatchers.io)
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()

}