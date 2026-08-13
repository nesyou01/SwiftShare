package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.models.FullDeviceInfo
import kotlinx.coroutines.flow.Flow

interface DiscoveryRepository {

    fun connectedDevices(): Flow<List<Device>>

    fun startDiscovery()
    fun stopDiscovery()

    suspend fun getFullDeviceInfo(qrData: String): FullDeviceInfo?


    /**
     *
     * @return true on accepted null on timeout or internet issue false on refuse
     */
    suspend fun sendRequest(device: Device): Boolean?

    suspend fun cancelRequest(device: Device)

}