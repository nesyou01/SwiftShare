package com.nesyou.swiftshare.data.connection.repositories

interface BroadcastRepository {


    suspend fun startBroadcast()
    fun stopBroadcast()


}