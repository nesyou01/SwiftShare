package com.nesyou.swiftshare.shared.di

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import coil3.PlatformContext
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.shared.db.AppDatabase
import com.nesyou.swiftshare.shared.db.AppDatabase.Companion.DATABASE_NAME
import com.nesyou.swiftshare.shared.utils.documentDirectory
import me.tatarka.inject.annotations.Provides

actual interface PlatformAppComponent {

    @Singleton
    @Provides
    fun provideAppDatabase(appDispatchers: AppDispatchers): AppDatabase {
        val dbFilePath = documentDirectory() + "/" + DATABASE_NAME
        return Room.databaseBuilder<AppDatabase>(
            name = dbFilePath,
        )
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(appDispatchers.io)
            .build()
    }

    @Singleton
    @Provides
    fun providesPlatformContext(): PlatformContext = PlatformContext.INSTANCE
}