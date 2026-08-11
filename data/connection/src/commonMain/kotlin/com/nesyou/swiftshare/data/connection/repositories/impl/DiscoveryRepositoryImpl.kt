package com.nesyou.swiftshare.data.connection.repositories.impl

import com.nesyou.swiftshare.common.domain.models.Device
import com.nesyou.swiftshare.data.connection.contants.QRConstants
import com.nesyou.swiftshare.data.connection.models.FullDeviceInfo
import com.nesyou.swiftshare.data.connection.models.RequestSendData
import com.nesyou.swiftshare.data.connection.repositories.DiscoveryRepository
import com.nesyou.swiftshare.data.connection.services.ShareDiscoveryService
import com.nesyou.swiftshare.data.connection.utils.Crypto
import com.nesyou.swiftshare.data.core.AppDispatchers
import com.nesyou.swiftshare.data.core.utils.currentDeviceType
import com.nesyou.swiftshare.data.core.utils.deviceName
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.path
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Inject

@Inject
class DiscoveryRepositoryImpl(
    private val shareDiscoveryService: ShareDiscoveryService,
    private val httpClient: HttpClient,
    private val appDispatchers: AppDispatchers,
    private val json: Json
) : DiscoveryRepository {

    override fun connectedDevices(): Flow<List<Device>> =
        shareDiscoveryService.devices.map { it.values.toList() }

    override fun startDiscovery() = shareDiscoveryService.start()

    override fun stopDiscovery() = shareDiscoveryService.stop()


    override suspend fun cancelRequest(device: Device) {
        withContext(appDispatchers.io) {
            try {
                httpClient.post(device.host) {
                    url {
                        path("request/cancel")
                    }
                }
            } catch (e: Exception) {

            }
        }
    }

    override suspend fun getFullDeviceInfo(qrData: String): FullDeviceInfo? =
        withContext(appDispatchers.io) {
            try {
                val data = Crypto.decrypt(qrData.removePrefix(QRConstants.APP_PREFIX))
                json.decodeFromString<FullDeviceInfo>(data)
            } catch (_: Exception) {
                null
            }
        }


    override suspend fun sendRequest(device: Device) {
        withContext(appDispatchers.io) {
            try {
                val request = RequestSendData(
                    deviceName = deviceName(),
                    deviceType = currentDeviceType().name,
                    fileName = "name hh"
                )

                httpClient.post(device.host) {
                    url {
                        path("request")
                    }
                    setBody(request)
                }
            } catch (e: Exception) {

            }
        }
    }

}
