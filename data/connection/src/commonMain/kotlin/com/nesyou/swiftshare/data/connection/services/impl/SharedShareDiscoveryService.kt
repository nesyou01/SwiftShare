package com.nesyou.swiftshare.data.connection.services.impl

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.services.ShareDiscoveryService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

abstract class SharedShareDiscoveryService : ShareDiscoveryService {

    private val _devices = MutableStateFlow<Map<String, Device>>(emptyMap())
    override val devices: StateFlow<Map<String, Device>> = _devices.asStateFlow()

    fun addDevice(device: Device, serviceName: String) {

        _devices.update {
            it.toMutableMap()
                .apply {
                    this[serviceName] = device
                }
        }
    }

    fun removeDevice(serviceName: String) {
        _devices.update {
            it.toMutableMap()
                .apply {
                    remove(serviceName)
                }
        }
    }

}