package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.repositories.DiscoveryRepository
import com.nesyou.swiftshare.data.connection.services.ShareDiscoveryService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.tatarka.inject.annotations.Inject

@Inject
class DiscoveryRepositoryImpl(
    private val shareDiscoveryService: ShareDiscoveryService
) : DiscoveryRepository {

    override fun connectedDevices(): Flow<List<Device>> =
        shareDiscoveryService.devices.map { it.values.toList() }

    override fun startDiscovery() = shareDiscoveryService.start()

    override fun stopDiscovery() = shareDiscoveryService.stop()

}
