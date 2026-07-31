package com.nesyou.swiftshare.data.connection.server

import com.nesyou.swiftshare.data.connection.contants.ServerConstants


interface Server {

    suspend fun start(port: Int = ServerConstants.PORT)

    suspend fun stop()

}
