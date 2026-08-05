package com.nesyou.swiftshare.data.connection.server

import me.tatarka.inject.annotations.Inject

@Inject
class PlatformLocalLocalServer : LocalServer {
    override suspend fun getServerPort(): Int =
        iosLocalLocalServer.getServerPort()

    override suspend fun start(port: Int) =
        iosLocalLocalServer.start(port)

    override suspend fun stop() =
        iosLocalLocalServer.stop()
}