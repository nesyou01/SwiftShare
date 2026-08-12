package com.nesyou.swiftshare.data.settings.di

import com.nesyou.swiftshare.data.core.scopes.Singleton
import com.nesyou.swiftshare.data.settings.repositories.SettingsRepository
import com.nesyou.swiftshare.data.settings.repositories.impl.SettingsRepositoryImpl
import me.tatarka.inject.annotations.Provides

interface DataSettingsComponent : PlatformDataSettingsComponent {

    @Provides
    @Singleton
    fun provideSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository = impl
}
