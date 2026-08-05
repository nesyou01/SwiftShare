package com.nesyou.swiftshare.data.connection.server.routing


abstract class CommonRouting {

    private val _routes = mutableListOf<CommonRoute<Any>>()
    val routes: List<CommonRoute<Any>> = _routes

    init {
        setup()
    }


    abstract fun setup()


    fun route(
        path: String,
        method: CommonHttpMethod = CommonHttpMethod.GET,
        build: suspend () -> CommonHttpResponse<Any>
    ) {
        _routes.add(
            CommonRoute(
                path = path,
                method = method,
                body = build
            )
        )
    }

}