package com.nesyou.swiftshare.data.connection.models

import kotlinx.serialization.Serializable

@Serializable
data class RequestSendData(
    val deviceName: String,
    val deviceType: String,
    val fileName: String
)