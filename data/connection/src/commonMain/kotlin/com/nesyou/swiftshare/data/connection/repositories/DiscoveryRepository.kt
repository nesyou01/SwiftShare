package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.common.domain.models.Device
import kotlinx.coroutines.flow.Flow

interface DiscoveryRepository {

    fun connectedDevices(): Flow<List<Device>>

    fun startDiscovery()
    fun stopDiscovery()

    suspend fun sendRequest(device: Device)

    suspend fun cancelRequest(device: Device)

}