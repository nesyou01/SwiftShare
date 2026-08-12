package com.nesyou.swiftshare.data.settings.repositories.impl

import com.nesyou.swiftshare.common.domain.models.Settings
import com.nesyou.swiftshare.common.domain.models.StableAppSettings
import com.nesyou.swiftshare.data.settings.local.AppSettingsDataSource
import com.nesyou.swiftshare.data.settings.mappers.toStableAppSettings
import com.nesyou.swiftshare.data.settings.repositories.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.tatarka.inject.annotations.Inject


@Inject
class SettingsRepositoryImpl(
    private val appSettingsDataSource: AppSettingsDataSource
) : SettingsRepository {


    override fun getAppSettingsFlow(): Flow<StableAppSettings> =
        appSettingsDataSource.data.map(Settings::toStableAppSettings)


}
