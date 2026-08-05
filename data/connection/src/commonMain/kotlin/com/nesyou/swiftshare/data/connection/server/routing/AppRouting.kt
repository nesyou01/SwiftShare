package com.nesyou.swiftshare.data.connection.server.routing

import io.ktor.utils.io.core.toByteArray
import me.tatarka.inject.annotations.Inject

@Inject
class AppRouting : CommonRouting() {


    override fun setup() {
        route("test") {
            CommonHttpResponse(
                response = "test2222".toByteArray()
            )
        }
    }


}