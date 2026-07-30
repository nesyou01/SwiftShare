package com.nesyou.swiftshare.data.connection.di

import com.nesyou.swiftshare.data.connection.nsd.PlatformShareBroadcast
import com.nesyou.swiftshare.data.connection.nsd.PlatformShareDiscovery
import com.nesyou.swiftshare.data.connection.nsd.ShareBroadcast
import com.nesyou.swiftshare.data.connection.nsd.ShareDiscovery
import com.nesyou.swiftshare.data.core.scopes.Singleton
import me.tatarka.inject.annotations.Provides

actual interface PlatformDataConnectionComponent {

    @Provides
    @Singleton
    fun provideShareBroadcast(impl: PlatformShareBroadcast): ShareBroadcast = impl

    @Provides
    @Singleton
    fun provideShareDiscovery(impl: PlatformShareDiscovery): ShareDiscovery = impl

}