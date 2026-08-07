package com.nesyou.swiftshare.data.connection.services

import com.nesyou.swiftshare.data.connection.models.ReceiveAskEvent
import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import kotlinx.coroutines.flow.Flow

interface ConnectionRequestService {

    val receiveEvent: Flow<ReceiveEvent>


    suspend fun waitForReceiveAskResult(id: String): ReceiveAskEvent?

    suspend fun onNewReceiveEvent(event: ReceiveEvent)

    suspend fun acceptReceive(id: String)

    suspend fun declineReceive(id: String? = null)

}