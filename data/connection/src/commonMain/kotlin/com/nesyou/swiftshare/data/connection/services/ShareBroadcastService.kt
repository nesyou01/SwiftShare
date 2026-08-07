package com.nesyou.swiftshare.data.connection.services

interface ShareBroadcastService {

    fun start(serverPort: Int, code: String)

    fun stop()

}