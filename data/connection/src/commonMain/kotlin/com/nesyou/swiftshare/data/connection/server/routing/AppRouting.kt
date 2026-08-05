package com.nesyou.swiftshare.data.connection.server.routing

import com.nesyou.swiftshare.data.connection.models.ConnectionEvent
import com.nesyou.swiftshare.data.connection.models.RequestSendData
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import io.ktor.utils.io.core.toByteArray
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Inject

@Inject
class AppRouting(
    private val connectionRequestService: ConnectionRequestService,
    private val json: Json
) : CommonRouting() {


    override fun setup() {
        route("request", CommonHttpMethod.POST) { data ->
            val request = json.decodeFromString<RequestSendData>(data)

            connectionRequestService.onNewEvent(ConnectionEvent.SendRequestEvent(request))

            CommonHttpResponse(
                response = "test2222".toByteArray()
            )
        }
    }


}