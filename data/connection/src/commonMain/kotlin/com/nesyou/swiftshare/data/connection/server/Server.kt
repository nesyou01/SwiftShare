package com.nesyou.swiftshare.data.connection.server

import com.nesyou.swiftshare.data.connection.contants.ServerConstants
import io.ktor.server.engine.ApplicationEngineFactory

expect val EngineFactory : ApplicationEngineFactory<*, *>

interface Server {

    suspend fun getServerPort(): Int

    suspend fun start(port: Int = ServerConstants.PORT)

    suspend fun stop()

}
