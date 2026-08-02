package com.nesyou.swiftshare.data.connection.services.impl

import com.nesyou.swiftshare.data.connection.models.ConnectionEvent
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import me.tatarka.inject.annotations.Inject

@Inject
class ConnectionRequestServiceImpl : ConnectionRequestService {

    private val _event = Channel<ConnectionEvent>()
    override val event by lazy { _event.receiveAsFlow() }


    override fun onNewEvent(event: ConnectionEvent) {
        _event.trySend(event)
    }

}
