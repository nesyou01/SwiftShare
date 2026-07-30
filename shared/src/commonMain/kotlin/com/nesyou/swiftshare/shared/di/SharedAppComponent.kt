package com.nesyou.swiftshare.shared.di

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.nesyou.swiftshare.data.connection.di.DataConnectionComponent
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.media.di.DataMediaComponent
import com.nesyou.swiftshare.shared.utils.platformImageLoaderConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import me.tatarka.inject.annotations.Provides

interface SharedAppComponent
    : DataMediaComponent,
    DataConnectionComponent,
    PlatformAppComponent,
    DBComponent {

    @Provides
    @Singleton
    fun provideAppDispatchers() =
        AppDispatchers(
            main = Dispatchers.Main,
            io = Dispatchers.IO,
            default = Dispatchers.Default
        )


    @Provides
    @Singleton
    fun provideImageLoader(
        platformContext: PlatformContext,
        appDispatchers: AppDispatchers
    ): ImageLoader =
        ImageLoader
            .Builder(platformContext)
            .coroutineContext(appDispatchers.io)
            .components {
                add(KtorNetworkFetcherFactory())
            }
            .apply { platformImageLoaderConfig() }
            .build()

}
