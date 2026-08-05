package com.nesyou.swiftshare.data.connection.server.routing

import me.tatarka.inject.annotations.Inject

@Inject
class AppRouting : CommonRouting() {


    override fun setup() {
        route("/") {
            CommonHttpResponse(
                response = "test"
            )
        }
    }


}