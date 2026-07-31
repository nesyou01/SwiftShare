package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.nsd.ShareDiscoveryService
import com.nesyou.swiftshare.data.connection.repositories.DiscoveryRepository
import kotlinx.coroutines.flow.StateFlow
import me.tatarka.inject.annotations.Inject

@Inject
class DiscoveryRepositoryImpl(
    private val shareDiscoveryService: ShareDiscoveryService
) : DiscoveryRepository {

    override val devices: StateFlow<List<Device>>
        get() = shareDiscoveryService.devices

    override fun startDiscovery() = shareDiscoveryService.start()

    override fun stopDiscovery() = shareDiscoveryService.stop()

}
