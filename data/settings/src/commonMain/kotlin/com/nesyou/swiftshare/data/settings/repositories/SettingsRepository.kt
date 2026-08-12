package com.nesyou.swiftshare.data.settings.repositories

import com.nesyou.swiftshare.common.domain.models.StableAppSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    fun getAppSettingsFlow(): Flow<StableAppSettings>

}
