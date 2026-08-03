package com.nesyou.swiftshare.data.connection.di

import com.nesyou.swiftshare.data.connection.server.LocalServerRoutingConfiguration
import com.nesyou.swiftshare.data.connection.services.PlatformLocalServerRoutingConfiguration
import com.nesyou.swiftshare.data.connection.services.PlatformShareBroadcastService
import com.nesyou.swiftshare.data.connection.services.PlatformShareDiscoveryService
import com.nesyou.swiftshare.data.connection.services.ShareBroadcastService
import com.nesyou.swiftshare.data.connection.services.ShareDiscoveryService
import com.nesyou.swiftshare.data.core.scopes.Singleton
import me.tatarka.inject.annotations.Provides

actual interface PlatformDataConnectionComponent {

    @Provides
    @Singleton
    fun provideShareBroadcast(impl: PlatformShareBroadcastService): ShareBroadcastService = impl

    @Provides
    @Singleton
    fun provideShareDiscovery(impl: PlatformShareDiscoveryService): ShareDiscoveryService = impl


    @Provides
    @Singleton
    fun provideLocalServerRoutingConfiguration(impl: PlatformLocalServerRoutingConfiguration): LocalServerRoutingConfiguration =
        impl
}