package com.nesyou.swiftshare.data.connection.di

import com.nesyou.swiftshare.data.connection.repositories.BroadcastRepository
import com.nesyou.swiftshare.data.connection.repositories.ConnectionRepository
import com.nesyou.swiftshare.data.connection.repositories.DiscoveryRepository
import com.nesyou.swiftshare.data.connection.repositories.impl.BroadcastRepositoryImpl
import com.nesyou.swiftshare.data.connection.repositories.impl.ConnectionRepositoryImpl
import com.nesyou.swiftshare.data.connection.repositories.impl.DiscoveryRepositoryImpl
import com.nesyou.swiftshare.data.connection.server.routing.AppRouting
import com.nesyou.swiftshare.data.connection.server.routing.CommonRouting
import com.nesyou.swiftshare.data.connection.services.ConnectionRequestService
import com.nesyou.swiftshare.data.connection.services.impl.ConnectionRequestServiceImpl
import com.nesyou.swiftshare.data.core.scopes.Singleton
import me.tatarka.inject.annotations.Provides

interface DataConnectionComponent : PlatformDataConnectionComponent {


    @Provides
    @Singleton
    fun provideDiscoveryRepository(impl: DiscoveryRepositoryImpl): DiscoveryRepository = impl



    @Provides
    @Singleton
    fun provideConnectionRepository(impl: ConnectionRepositoryImpl): ConnectionRepository = impl


    @Provides
    @Singleton
    fun provideBroadcastRepository(impl: BroadcastRepositoryImpl): BroadcastRepository = impl

    @Provides
    @Singleton
    fun provideConnectionRequestService(impl: ConnectionRequestServiceImpl): ConnectionRequestService = impl

    @Provides
    @Singleton
    fun provideCommonRouting(impl: AppRouting): CommonRouting = impl

}
