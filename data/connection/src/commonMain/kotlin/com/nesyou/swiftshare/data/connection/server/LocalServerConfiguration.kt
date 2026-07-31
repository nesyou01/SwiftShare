package com.nesyou.swiftshare.data.connection.server

import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject


@Inject
class LocalServerConfiguration {

    val localServerRouting: Routing.() -> Unit = {
    }

}