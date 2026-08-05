package com.nesyou.swiftshare.data.connection.server

import kotlin.experimental.ExperimentalObjCName


lateinit var iosLocalLocalServer: LocalServer


@OptIn(ExperimentalObjCName::class)
fun iosLocalServerProvider(server: LocalServer) {
    iosLocalLocalServer = server
}
