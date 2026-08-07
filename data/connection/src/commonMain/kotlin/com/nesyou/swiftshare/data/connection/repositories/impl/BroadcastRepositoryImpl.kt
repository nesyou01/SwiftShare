package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import com.nesyou.swiftshare.data.connection.repositories.BroadcastRepository
import com.nesyou.swiftshare.data.connection.server.LocalServer
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import com.nesyou.swiftshare.data.connection.services.ShareBroadcastService
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.utils.AppLogger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import me.tatarka.inject.annotations.Inject

@Inject
class BroadcastRepositoryImpl(
    private val shareBroadcastService: ShareBroadcastService,
    private val localServer: LocalServer,
    private val appDispatchers: AppDispatchers,
    private val connectionRequestService: ConnectionRequestService
) : BroadcastRepository {

    override val event: Flow<ReceiveEvent>
        get() = connectionRequestService.receiveEvent

    override suspend fun startBroadcast(): String =
        withContext(appDispatchers.io) {
            try {
                val code = generateCode()

                localServer.start()

                val port = localServer.getServerPort()

                AppLogger.i(tag = "BroadcastRepository") { "Start Broadcast and server at port: $port" }

                shareBroadcastService.start(port, code)

                code
            } catch (e: Exception) {
                AppLogger.e(tag = "BroadcastRepository", throwable = e)
                throw e
            }
        }

    override fun stopBroadcast() = shareBroadcastService.stop()


    override suspend fun acceptReceive(id: String) =
        connectionRequestService.acceptReceive(id)


    override suspend fun declineReceive(id: String) =
        connectionRequestService.declineReceive(id)


    private fun generateCode(): String {
        val chars = "0123456789"

        fun part() = (1..3)
            .map { chars.random() }
            .joinToString("")

        return "${part()}-${part()}"
    }
}
