package com.nesyou.swiftshare.data.settings.local

import androidx.datastore.core.okio.OkioSerializer
import com.nesyou.swiftshare.data.settings.models.AppSettings
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Inject
import okio.BufferedSink
import okio.BufferedSource
import okio.use

@Inject
class AppSettingsSerializer(
    private val json: Json
) : OkioSerializer<AppSettings> {

    override val defaultValue = AppSettings()

    override suspend fun readFrom(source: BufferedSource): AppSettings =
        json.decodeFromString(source.use { it.readUtf8() })

    override suspend fun writeTo(t: AppSettings, sink: BufferedSink) {
        sink.use {
            it.writeUtf8(json.encodeToString(t))
        }
    }

}