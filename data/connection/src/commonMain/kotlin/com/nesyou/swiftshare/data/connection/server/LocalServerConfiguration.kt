package com.nesyou.swiftshare.data.connection.server

import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import me.tatarka.inject.annotations.Inject


@Inject
class LocalServerConfiguration {

    val localServerRouting: Routing.() -> Unit = {

        get("/") {
            call.respondText("salam")
        }
    }

}