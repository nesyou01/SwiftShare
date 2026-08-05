package com.nesyou.swiftshare.data.connection.server.routing

data class CommonHttpResponse<T>(
    val statusCode: CommonHttpStatusCode = CommonHttpStatusCode(200),
    val response: T
)
