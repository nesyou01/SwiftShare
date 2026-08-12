package com.nesyou.swiftshare.data.settings.models

import com.nesyou.swiftshare.common.domain.models.Settings
import com.nesyou.swiftshare.data.core.utils.deviceName
import kotlinx.serialization.Serializable


@Serializable
data class AppSettings(
    override val deviceName: String = deviceName(),
    override val isVisible: Boolean = true,
    override val downloadLocation: String = "/"
) : Settings {

    companion object {
        const val FILE_NAME = "settings"
    }

}
