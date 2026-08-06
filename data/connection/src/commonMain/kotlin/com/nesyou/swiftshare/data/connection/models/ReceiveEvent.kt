package com.nesyou.swiftshare.data.connection.models

sealed interface ReceiveEvent {

    data class ReceiveRequestEvent(val id: String, val data: RequestSendData) : ReceiveEvent

}