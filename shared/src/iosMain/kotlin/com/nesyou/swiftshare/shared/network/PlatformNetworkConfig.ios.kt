package com.nesyou.swiftshare.shared.network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin


actual val NetworkEngineFactory: HttpClientEngine
    get() = Darwin.create()
