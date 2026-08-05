package com.nesyou.swiftshare.data.connection.server.routing

data class CommonRoute<T>(
    val path: String,
    val method: CommonHttpMethod,
    val body: suspend () -> CommonHttpResponse<T>
)
