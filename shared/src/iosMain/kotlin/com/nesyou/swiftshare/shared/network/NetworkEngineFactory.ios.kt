package com.nesyou.swiftshare.shared.network

import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.darwin.Darwin

actual val NetworkEngineFactory: HttpClientEngineFactory<*>
    get() = Darwin