package com.nesyou.swiftshare.data.connection.services

import android.content.Context
import com.nesyou.swiftshare.data.connection.server.LocalServerRoutingConfiguration
import io.ktor.network.tls.certificates.buildKeyStore
import io.ktor.network.tls.certificates.saveToFile
import io.ktor.server.engine.ApplicationEngine
import io.ktor.server.engine.sslConnector
import me.tatarka.inject.annotations.Inject
import java.io.File
import java.security.KeyStore

@Inject
class PlatformLocalServerRoutingConfiguration(
    private val context: Context
) : LocalServerRoutingConfiguration {

    override fun envConfig(conf: ApplicationEngine.Configuration) {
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

        conf.sslConnector(
            keyStore = keyStore,
            keyAlias = "sampleAlias",
            keyStorePassword = { "123456".toCharArray() },
            privateKeyPassword = { "foobar".toCharArray() }
        ) {
            port = 0
            keyStorePath = keyStoreFile
        }
    }
}