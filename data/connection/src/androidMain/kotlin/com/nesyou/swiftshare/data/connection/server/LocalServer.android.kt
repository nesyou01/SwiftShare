package com.nesyou.swiftshare.data.connection.server

import android.content.Context
import com.nesyou.swiftshare.data.core.utils.AppLogger
import io.ktor.network.tls.certificates.buildKeyStore
import io.ktor.network.tls.certificates.saveToFile
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.ApplicationEngine
import io.ktor.server.engine.EmbeddedServer
import io.ktor.server.engine.embeddedServer
import io.ktor.server.engine.sslConnector
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.routing.routing
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import me.tatarka.inject.annotations.Inject
import java.io.File
import java.security.KeyStore

@Inject
class PlatformLocalServer(
    private val context: Context,
    private val routing: LocalServerRouting
) : LocalServer {
    private val lock = Mutex()

    private var server: EmbeddedServer<*, *>? =
        null

    override suspend fun start(port: Int) {
        if (server != null)
            return

        AppLogger.i(tag = "LocalServer") { "Attempt to start server" }
        try {
            server = embeddedServer(
                factory = Netty,
                configure = {
                    envConfig()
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

        return connectors.first().port
    }

    private fun ApplicationEngine.Configuration.envConfig() {
        val keyStoreFile = File(context.filesDir, "keystore.jks")

        val keyStore = if (keyStoreFile.exists()) {
            KeyStore.getInstance(KeyStore.getDefaultType()).apply {
                keyStoreFile.inputStream().use {
                    load(it, "123456".toCharArray())
                }
            }
        } else {
            buildKeyStore {
                certificate("sampleAlias") {
                    password = "foobar"
                    domains = listOf("127.0.0.1", "localhost", "0.0.0.0")
                }
            }.apply {
                saveToFile(keyStoreFile, "123456")
            }
        }

        sslConnector(
            keyStore = keyStore,
            keyAlias = "sampleAlias",
            keyStorePassword = { "123456".toCharArray() },
            privateKeyPassword = { "foobar".toCharArray() }
        ) {
            port = 0
            keyStorePath = keyStoreFile
        }
    }


    override suspend fun stop() = lock.withLock {
        AppLogger.i(tag = "LocalServer") { "stop server" }

        server?.stopSuspend()
        server = null
    }

}