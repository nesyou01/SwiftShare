package com.nesyou.swiftshare.data.connection.server

import com.nesyou.swiftshare.data.connection.server.routing.CommonHttpMethod
import com.nesyou.swiftshare.data.connection.server.routing.CommonHttpStatusCode
import com.nesyou.swiftshare.data.connection.server.routing.CommonRouting
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receiveText
import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

@Inject
class LocalServerRouting(
    private val commonRouting: CommonRouting
) {

    val localServerRouting: Routing.() -> Unit = {
        commonRouting.routes.forEach {
            route(
                path = it.path,
                method = it.method.toHttpMethod()
            ) {
                handle {
                    val request = if (it.method == CommonHttpMethod.POST) {
                        call.receiveText()
                    } else null
                    val response = it.body(request)

                    call.respondText(
                        status = response.statusCode.toHttpStatusCode(),
                        text = "response.response"
                    )
                }
            }
        }
    }

    private fun CommonHttpMethod.toHttpMethod() =
        when (this) {
            CommonHttpMethod.GET -> HttpMethod.Get
            CommonHttpMethod.POST -> HttpMethod.Post
        }

    private fun CommonHttpStatusCode.toHttpStatusCode(): HttpStatusCode =
        HttpStatusCode(value = value, description = "")

}