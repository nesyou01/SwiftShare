package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.models.FullDeviceInfo
import com.nesyou.swiftshare.data.connection.models.RequestResult
import kotlinx.coroutines.flow.Flow

interface DiscoveryRepository {

    fun connectedDevices(): Flow<List<Device>>

    fun startDiscovery()
    fun stopDiscovery()

    suspend fun getFullDeviceInfo(qrData: String): FullDeviceInfo?


    suspend fun sendRequest(device: Device): RequestResult

    suspend fun cancelRequest(device: Device)

}