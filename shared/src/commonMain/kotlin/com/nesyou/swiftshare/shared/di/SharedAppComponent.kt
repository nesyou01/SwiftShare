package com.nesyou.swiftshare.shared.di

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.nesyou.swiftshare.data.connection.di.DataConnectionComponent
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.core.utils.AppLogger
import com.nesyou.swiftshare.data.media.di.DataMediaComponent
import com.nesyou.swiftshare.data.settings.di.DataSettingsComponent
import com.nesyou.swiftshare.shared.network.NetworkEngineFactory
import com.nesyou.swiftshare.shared.utils.platformImageLoaderConfig
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Provides

interface SharedAppComponent
    : DataMediaComponent,
    DataConnectionComponent,
    PlatformAppComponent,
    DataSettingsComponent,
    DBComponent {

    @Provides
    @Singleton
    fun provideJson(): Json = Json { ignoreUnknownKeys = true }

    @Provides
    @Singleton
    fun provideHttpClient(json: Json): HttpClient =
        HttpClient(NetworkEngineFactory) {
            defaultRequest {
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
            }


            install(ContentNegotiation) {
                json(json)
            }

            install(Logging) {
                level = LogLevel.ALL
                logger = object : Logger {
                    override fun log(message: String) {
                        AppLogger.i(tag = "HTTP") { message }
                    }
                }
            }
        }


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
