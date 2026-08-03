package com.nesyou.swiftshare.data.connection.server

import io.ktor.server.engine.ApplicationEngine
import io.ktor.server.engine.connector
import me.tatarka.inject.annotations.Inject

@Inject
class PlatformLocalServerRoutingConfiguration : LocalServerRoutingConfiguration {

    override fun envConfig(conf: ApplicationEngine.Configuration) {
        conf.connector {
            port = 0
        }
    }

}