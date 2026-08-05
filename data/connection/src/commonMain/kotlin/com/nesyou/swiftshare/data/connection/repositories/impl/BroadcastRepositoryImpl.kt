package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.data.connection.repositories.BroadcastRepository
import com.nesyou.swiftshare.data.connection.server.LocalServer
import com.nesyou.swiftshare.data.connection.services.ShareBroadcastService
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.utils.AppLogger
import kotlinx.coroutines.withContext
import me.tatarka.inject.annotations.Inject

@Inject
class BroadcastRepositoryImpl(
    private val shareBroadcastService: ShareBroadcastService,
    private val localServer: LocalServer,
    private val appDispatchers: AppDispatchers
) : BroadcastRepository {

    override suspend fun startBroadcast() {
        withContext(appDispatchers.io) {
            try {
                localServer.start()

                val port = localServer.getServerPort()

                AppLogger.i(tag = "BroadcastRepository") { "Start Broadcast and server at port: $port" }

                shareBroadcastService.start(port)
            } catch (e: Exception) {
                AppLogger.e(tag = "BroadcastRepository", throwable = e)
            }
        }

    }

    override fun stopBroadcast() = shareBroadcastService.stop()

}
