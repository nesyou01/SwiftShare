package com.nesyou.swiftshare.data.connection.server.impl

import com.nesyou.swiftshare.data.connection.server.LocalServerConfiguration
import com.nesyou.swiftshare.data.connection.server.Server
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.utils.AppLogger
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.cio.CIO
import io.ktor.server.cio.CIOApplicationEngine
import io.ktor.server.engine.EmbeddedServer
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.routing.routing
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import me.tatarka.inject.annotations.Inject

@Inject
class LocalServerImpl(
    private val appDispatchers: AppDispatchers,
    private val configuration: LocalServerConfiguration
) : Server {
    private val lock = Mutex()

    private var server: EmbeddedServer<CIOApplicationEngine, CIOApplicationEngine.Configuration>? =
        null

    val ss = CoroutineExceptionHandler { context, throwable ->
        println("LocalServer ${throwable}")
    }


    override suspend fun start(port: Int) {
        if (server != null)
            return

        AppLogger.i(tag = "LocalServer") { "Attempt to start server" }
        try {
            server = embeddedServer(
                factory = CIO,
                port = port,
            ) {
                install(ContentNegotiation) {
                    json()
                }

                routing(configuration.localServerRouting)
            }.startSuspend()
        } catch (e: Exception) {
            AppLogger.e(tag = "LocalServer", throwable = e)
        }
    }

    override suspend fun getServerPort(): Int {
        val server = requireNotNull(server) { "Start server first" }

        val connectors = server.engine.resolvedConnectors()

        return connectors.first().port
    }


    override suspend fun stop() = withContext(appDispatchers.io) {
        lock.withLock {
            AppLogger.i(tag = "LocalServer") { "stop server" }

            server?.stopSuspend()
            server = null
        }
    }

}