package com.nesyou.swiftshare.data.connection.services.impl

import com.nesyou.swiftshare.data.connection.models.ReceiveAskEvent
import com.nesyou.swiftshare.data.connection.models.ReceiveEvent
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import com.nesyou.swiftshare.data.core.utils.toCommonFlow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.withTimeoutOrNull
import me.tatarka.inject.annotations.Inject
import kotlin.time.Duration.Companion.seconds

@Inject
class ConnectionRequestServiceImpl : ConnectionRequestService {

    private val _receiveEvent = Channel<ReceiveEvent>()
    override val receiveEvent = _receiveEvent.receiveAsFlow().toCommonFlow()

    private val _receiveAskEvent = Channel<ReceiveAskEvent>()


    override suspend fun waitForReceiveAskResult(id: String): ReceiveAskEvent? =
        withTimeoutOrNull(45.seconds) {
            var result: ReceiveAskEvent?
            while (true) {
                val r = _receiveAskEvent.receive()

                if (r.id == id) {
                    result = r
                    break
                }
            }
            result
        }

    override suspend fun acceptReceive(id: String) =
        _receiveAskEvent.send(ReceiveAskEvent.Accept(id))

    override suspend fun declineReceive(id: String) =
        _receiveAskEvent.send(ReceiveAskEvent.Decline(id))


    override suspend fun onNewReceiveEvent(event: ReceiveEvent) {
        _receiveEvent.send(event)
    }

}
