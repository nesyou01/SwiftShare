package com.nesyou.swiftshare.data.connection.models

sealed interface ReceiveAskEvent {
    val id: String?

    data class Accept(override val id: String) : ReceiveAskEvent
    data class Decline(override val id: String?) : ReceiveAskEvent
}