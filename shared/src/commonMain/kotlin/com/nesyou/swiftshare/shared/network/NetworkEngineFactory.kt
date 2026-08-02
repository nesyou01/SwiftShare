package com.nesyou.swiftshare.shared.network

import io.ktor.client.engine.HttpClientEngineFactory

expect val NetworkEngineFactory: HttpClientEngineFactory<*>