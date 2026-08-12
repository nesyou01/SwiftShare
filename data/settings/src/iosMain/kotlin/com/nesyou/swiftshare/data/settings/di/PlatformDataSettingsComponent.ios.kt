package com.nesyou.swiftshare.data.settings.di

import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.OkioStorage
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.settings.local.AppSettingsDataSource
import com.nesyou.swiftshare.data.settings.local.AppSettingsSerializer
import com.nesyou.swiftshare.data.settings.models.AppSettings
import kotlinx.cinterop.ExperimentalForeignApi
import me.tatarka.inject.annotations.Provides
import okio.FileSystem
import okio.Path.Companion.toPath
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

actual interface PlatformDataSettingsComponent {

    @OptIn(ExperimentalForeignApi::class)
    @Provides
    @Singleton
    fun providesAppSettingsDataSource(serializer: AppSettingsSerializer): AppSettingsDataSource =
        DataStoreFactory.create(
            storage =
                OkioStorage(
                    fileSystem = FileSystem.SYSTEM,
                    serializer = serializer,
                    producePath = {
                        val documentDirectory: NSURL? =
                            NSFileManager.defaultManager.URLForDirectory(
                                directory = NSDocumentDirectory,
                                inDomain = NSUserDomainMask,
                                appropriateForURL = null,
                                create = false,
                                error = null,
                            )
                        (requireNotNull(documentDirectory).path + "/" + AppSettings.FILE_NAME).toPath()
                    },
                ),
        )

}