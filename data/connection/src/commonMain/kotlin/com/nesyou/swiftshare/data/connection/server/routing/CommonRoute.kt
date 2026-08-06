package com.nesyou.swiftshare.data.connection.server.routing

data class CommonRoute(
    val path: String,
    val method: CommonHttpMethod,
    val body: suspend (data: String?) -> CommonHttpResponse
)
