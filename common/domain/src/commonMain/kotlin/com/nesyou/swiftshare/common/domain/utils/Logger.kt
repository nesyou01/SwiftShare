package com.nesyou.swiftshare.common.domain.utils

interface Logger {

    fun v(throwable: Throwable? = null, tag: String = "", message: () -> String)


    fun d(throwable: Throwable? = null, tag: String = "", message: () -> String)


    fun i(throwable: Throwable? = null, tag: String = "", message: () -> String)


    fun w(throwable: Throwable? = null, tag: String = "", message: () -> String)


    fun e(throwable: Throwable? = null, tag: String = "", message: () -> String = { "" })

}