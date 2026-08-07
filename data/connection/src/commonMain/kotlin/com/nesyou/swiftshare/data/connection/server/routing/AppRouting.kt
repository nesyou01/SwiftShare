package com.nesyou.swiftshare.data.connection.server.routing

import com.nesyou.swiftshare.data.connection.contants.ReceiveResultCodes
import com.nesyou.swiftshare.data.connection.models.ReceiveAskEvent
import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import com.nesyou.swiftshare.data.connection.models.RequestSendData
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import com.nesyou.swiftshare.data.core.utils.AppLogger
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Inject
import kotlin.uuid.Uuid

@Inject
class AppRouting(
    private val connectionRequestService: ConnectionRequestService,
    private val json: Json
) : CommonRouting() {


    override fun setup() {
        route(
            path = "request",
            method = CommonHttpMethod.POST
        ) { data ->
            val request = json.decodeFromString<RequestSendData>(data!!)
            val id = Uuid.random().toString()

            connectionRequestService.onNewReceiveEvent(
                ReceiveEvent.ReceiveRequestEvent(
                    id = id,
                    data = request
                )
            )

            val result = connectionRequestService.waitForReceiveAskResult(id)

            AppLogger.d(tag = "HTTP-request") { "Request result $result" }

            CommonHttpResponse(
                statusCode = CommonHttpStatusCode(
                    value = when (result) {
                        is ReceiveAskEvent.Accept -> ReceiveResultCodes.ACCEPTED
                        is ReceiveAskEvent.Decline -> ReceiveResultCodes.DENIED
                        null -> ReceiveResultCodes.TIMEOUT
                    }
                )
            )
        }

        route(
            path = "request/cancel",
            method = CommonHttpMethod.POST
        ) {
            connectionRequestService.declineReceive()
            connectionRequestService.onNewReceiveEvent(ReceiveEvent.Empty)
            CommonHttpResponse()
        }
    }


}