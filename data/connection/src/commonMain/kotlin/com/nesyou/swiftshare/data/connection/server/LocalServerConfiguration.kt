package com.nesyou.swiftshare.data.connection.server

import com.nesyou.swiftshare.data.connection.models.ConnectionEvent
import com.nesyou.swiftshare.data.connection.models.RequestSendData
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import io.ktor.server.routing.Routing
import io.ktor.server.routing.post
import me.tatarka.inject.annotations.Inject


@Inject
class LocalServerConfiguration(
    private val connectionRequestService: ConnectionRequestService
) {

    val localServerRouting: Routing.() -> Unit = {
        post<RequestSendData>("/request") {
            connectionRequestService.onNewEvent(ConnectionEvent.SendRequestEvent(it))
        }
    }

}