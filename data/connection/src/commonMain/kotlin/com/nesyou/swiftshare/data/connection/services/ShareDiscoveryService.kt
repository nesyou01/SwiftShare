package com.nesyou.swiftshare.data.connection.services

import com.nesyou.swiftshare.common.domain.models.Device
import kotlinx.coroutines.flow.StateFlow

interface ShareDiscoveryService {

    val devices: StateFlow<Map<String, Device>>

    fun start()

    fun stop()
}