package com.nesyou.swiftshare.data.connection.services

interface ShareBroadcastService {

    fun start(serverPort: Int)

    fun stop()

}