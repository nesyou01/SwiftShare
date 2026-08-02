package com.nesyou.swiftshare.data.connection.models

sealed interface ConnectionEvent {


    data class SendRequestEvent(val data: RequestSendData) : ConnectionEvent

}