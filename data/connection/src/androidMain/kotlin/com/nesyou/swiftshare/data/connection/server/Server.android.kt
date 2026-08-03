package com.nesyou.swiftshare.data.connection.server

import io.ktor.server.engine.ApplicationEngineFactory
import io.ktor.server.netty.Netty

actual val EngineFactory: ApplicationEngineFactory<*, *>
    get() = Netty