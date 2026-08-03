package com.nesyou.swiftshare.data.connection.server

import io.ktor.server.cio.CIO
import io.ktor.server.engine.ApplicationEngineFactory

actual val EngineFactory: ApplicationEngineFactory<*, *>
    get() = CIO