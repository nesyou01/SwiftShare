package com.nesyou.swiftshare.data.connection.server.routing

data class CommonHttpResponse(
    val statusCode: CommonHttpStatusCode = CommonHttpStatusCode(200),
    val response: ByteArray = byteArrayOf()
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false

        other as CommonHttpResponse

        if (statusCode != other.statusCode) return false
        if (!response.contentEquals(other.response)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = statusCode.hashCode()
        result = 31 * result + response.contentHashCode()
        return result
    }
}
