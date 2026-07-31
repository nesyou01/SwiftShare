package com.nesyou.swiftshare.data.connection.di

import com.nesyou.swiftshare.data.connection.nsd.PlatformShareBroadcast
import com.nesyou.swiftshare.data.connection.nsd.PlatformShareDiscoveryService
import com.nesyou.swiftshare.data.connection.nsd.ShareBroadcastService
import com.nesyou.swiftshare.data.connection.nsd.ShareDiscoveryService
import com.nesyou.swiftshare.data.core.scopes.Singleton
import me.tatarka.inject.annotations.Provides

actual interface PlatformDataConnectionComponent {

    @Provides
    @Singleton
    fun provideShareBroadcast(impl: PlatformShareBroadcast): ShareBroadcastService = impl

    @Provides
    @Singleton
    fun provideShareDiscovery(impl: PlatformShareDiscoveryService): ShareDiscoveryService = impl

}