package com.nesyou.swiftshare.data.connection.services

import com.nesyou.swiftshare.data.connection.models.ConnectionEvent
import kotlinx.coroutines.flow.Flow

interface ConnectionRequestService {

    val event: Flow<ConnectionEvent>

    fun onNewEvent(event: ConnectionEvent)

}