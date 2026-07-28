package com.nesyou.swiftshare.data.media.di

import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.media.repositories.MediaRepository
import com.nesyou.swiftshare.data.media.repositories.impl.MediaRepositoryImpl
import me.tatarka.inject.annotations.Provides

interface DataMediaComponent : PlatformDataMediaComponent {


    @Provides
    @Singleton
    fun providesMediaRepository(impl: MediaRepositoryImpl): MediaRepository = impl


}