package com.nesyou.swiftshare.common.domain.models

data class StableAppSettings(
    override val deviceName: String,
    override val isVisible: Boolean,
    override val downloadLocation: String
) : Settings
