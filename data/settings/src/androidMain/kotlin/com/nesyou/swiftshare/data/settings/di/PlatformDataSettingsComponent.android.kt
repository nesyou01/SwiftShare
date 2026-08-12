package com.nesyou.swiftshare.data.settings.di

import android.content.Context
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.OkioStorage
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.settings.local.AppSettingsDataSource
import com.nesyou.swiftshare.data.settings.local.AppSettingsSerializer
import com.nesyou.swiftshare.data.settings.models.AppSettings
import me.tatarka.inject.annotations.Provides
import okio.FileSystem
import okio.Path.Companion.toPath

actual interface PlatformDataSettingsComponent {

    @Provides
    @Singleton
    fun provideAppSettingsDataSource(
        context: Context,
        serializer: AppSettingsSerializer
    ): AppSettingsDataSource =
        DataStoreFactory.create(
            storage =
                OkioStorage(
                    fileSystem = FileSystem.SYSTEM,
                    serializer = serializer,
                    producePath = {
                        context.filesDir.resolve(AppSettings.FILE_NAME).absolutePath.toPath()
                    },
                ),
        )

}