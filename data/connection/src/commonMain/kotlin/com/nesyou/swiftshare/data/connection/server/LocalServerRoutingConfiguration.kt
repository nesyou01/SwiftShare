package com.nesyou.swiftshare.data.connection.server

import io.ktor.server.engine.ApplicationEngine

interface LocalServerRoutingConfiguration {

    fun envConfig(conf: ApplicationEngine.Configuration)

}