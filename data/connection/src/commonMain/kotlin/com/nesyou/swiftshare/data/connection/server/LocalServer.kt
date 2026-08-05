package com.nesyou.swiftshare.data.connection.server

import com.nesyou.swiftshare.data.connection.contants.ServerConstants

interface LocalServer {

    suspend fun getServerPort(): Int

    suspend fun start(port: Int = ServerConstants.PORT)

    suspend fun stop()

}
