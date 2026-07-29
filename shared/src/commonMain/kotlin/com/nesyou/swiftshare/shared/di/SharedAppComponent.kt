package com.nesyou.swiftshare.shared.di

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.media.di.DataMediaComponent
import me.tatarka.inject.annotations.Provides

interface SharedAppComponent
    : DataMediaComponent,
    PlatformAppComponent,
    DBComponent {


    @Provides
    @Singleton
    fun provideImageLoader(platformContext: PlatformContext): ImageLoader =
        ImageLoader
            .Builder(platformContext)
            .components {
                add(KtorNetworkFetcherFactory())

            }
            .build()

}
