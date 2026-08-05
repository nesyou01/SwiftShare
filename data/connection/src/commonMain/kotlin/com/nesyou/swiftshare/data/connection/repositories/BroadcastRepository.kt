package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.data.connection.models.ConnectionEvent
import kotlinx.coroutines.flow.Flow

interface BroadcastRepository {
    val event: Flow<ConnectionEvent>

    suspend fun startBroadcast()
    fun stopBroadcast()


}