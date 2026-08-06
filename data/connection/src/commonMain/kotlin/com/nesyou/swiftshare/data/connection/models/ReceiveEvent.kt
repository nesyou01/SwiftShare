package com.nesyou.swiftshare.data.connection.models

sealed interface ReceiveEvent {

    data object Empty : ReceiveEvent
    data class ReceiveRequestEvent(val id: String, val data: RequestSendData) : ReceiveEvent

}