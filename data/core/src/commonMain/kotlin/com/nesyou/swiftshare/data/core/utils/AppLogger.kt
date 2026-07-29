package com.nesyou.swiftshare.data.core.utils

import co.touchlab.kermit.DefaultFormatter
import co.touchlab.kermit.Logger
import co.touchlab.kermit.loggerConfigInit
import co.touchlab.kermit.platformLogWriter

private val logger = object : Logger(
    loggerConfigInit(platformLogWriter(DefaultFormatter)),
) {}


object AppLogger : com.nesyou.swiftshare.common.domain.utils.Logger {

    override fun v(throwable: Throwable?, tag: String, message: () -> String) {
        logger.v(throwable, tag, message)
    }

    override fun d(throwable: Throwable?, tag: String, message: () -> String) {
        logger.d(throwable, tag, message)
    }

    override fun i(throwable: Throwable?, tag: String, message: () -> String) {
        logger.i(throwable, tag, message)
    }

    override fun w(throwable: Throwable?, tag: String, message: () -> String) {
        logger.w(throwable, tag, message)
    }

    override fun e(throwable: Throwable?, tag: String, message: () -> String) {
        logger.e(throwable, tag, message)
    }

}