package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.data.connection.nsd.ShareBroadcastService
import com.nesyou.swiftshare.data.connection.repositories.BroadcastRepository
import me.tatarka.inject.annotations.Inject

@Inject
class BroadcastRepositoryImpl(
    private val shareBroadcastService: ShareBroadcastService
) : BroadcastRepository {

    override fun startBroadcast() = shareBroadcastService.start()

    override fun stopBroadcast() = shareBroadcastService.stop()

}
