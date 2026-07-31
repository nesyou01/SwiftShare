package com.nesyou.swiftshare.data.connection.nsd

import com.nesyou.swiftshare.common.domain.models.Device
import kotlinx.coroutines.flow.StateFlow

interface ShareDiscoveryService {

    val devices: StateFlow<List<Device>>

    fun start()

    fun stop()
}