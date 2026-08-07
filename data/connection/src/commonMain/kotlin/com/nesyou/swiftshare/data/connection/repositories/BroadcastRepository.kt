package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import kotlinx.coroutines.flow.Flow

interface BroadcastRepository {
    val event: Flow<ReceiveEvent>


    /**
     * Start server and nsd service
     *
     * @return device id
     */
    suspend fun startBroadcast(): String

    fun stopBroadcast()

    suspend fun acceptReceive(id: String)

    suspend fun declineReceive(id: String)

}