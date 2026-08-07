package com.nesyou.swiftshare.data.connection.services

import android.content.Context
import android.content.Intent
import me.tatarka.inject.annotations.Inject


@Inject
class PlatformShareBroadcastService(
    private val appContext: Context
) : ShareBroadcastService {

    override fun start(serverPort: Int, code: String) {
        val intent = Intent(
            appContext,
            PlatformNSDService::class.java,
        )
        intent.putExtra(PORT_KEY, serverPort)
        intent.putExtra(CODE_KEY, code)
        appContext.startService(intent)
    }

    override fun stop() {
        val intent = Intent(
            appContext,
            PlatformNSDService::class.java,
        )
        appContext.stopService(intent)
    }

    companion object {
        const val PORT_KEY = "port"
        const val CODE_KEY = "code"
    }
}
