package com.nesyou.swiftshare.data.connection.repositories

import com.nesyou.swiftshare.common.domain.models.Device
import kotlinx.coroutines.flow.StateFlow

interface DiscoveryRepository {

    val devices: StateFlow<List<Device>>


    fun startDiscovery()
    fun stopDiscovery()


}