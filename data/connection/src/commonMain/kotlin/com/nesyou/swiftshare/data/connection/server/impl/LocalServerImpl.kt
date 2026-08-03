package com.nesyou.swiftshare.data.connection.server.impl

import com.nesyou.swiftshare.data.connection.server.EngineFactory
import com.nesyou.swiftshare.data.connection.server.LocalServerRouting
import com.nesyou.swiftshare.data.connection.server.LocalServerRoutingConfiguration
import com.nesyou.swiftshare.data.connection.server.Server
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.utils.AppLogger
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.EmbeddedServer
import io.ktor.server.engine.connector
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.routing.routing
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import me.tatarka.inject.annotations.Inject

@Inject
class LocalServerImpl(
    private val appDispatchers: AppDispatchers,
    private val routing: LocalServerRouting,
    private val configuration: LocalServerRoutingConfiguration
) : Server {
    private val lock = Mutex()

    private var server: EmbeddedServer<*, *>? =
        null

    override suspend fun start(port: Int) {
        if (server != null)
            return

        AppLogger.i(tag = "LocalServer") { "Attempt to start server" }
        try {
            server = embeddedServer(
                factory = EngineFactory,
                configure = {
                    connector {
                        this.port = port
                    }

                    configuration.envConfig(this)
                }
            ) {
                install(ContentNegotiation) {
                    json()
                }

                routing(routing.localServerRouting)
            }.startSuspend()
        } catch (e: Exception) {
            AppLogger.e(tag = "LocalServer", throwable = e)
        }
    }

    override suspend fun getServerPort(): Int {
        val server = requireNotNull(server) { "Start server first" }

        val connectors = server.engine.resolvedConnectors()

        for (connector in connectors) {
            println("UNESS PORT ${connector.host}:${connector.port}")
        }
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