package com.nesyou.swiftshare.data.media.di

import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.media.providers.MediaProvider
import com.nesyou.swiftshare.data.media.providers.PlatformMediaProvider
import me.tatarka.inject.annotations.Provides

actual interface PlatformDataMediaComponent {


    @Singleton
    @Provides
    fun providesPlatformMediaProvider(impl: PlatformMediaProvider): MediaProvider = impl


}