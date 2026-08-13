package com.nesyou.swiftshare.data.connection.models

sealed interface RequestResult {
    data object Accepted : RequestResult
    data object Denied : RequestResult
    data object Timeout : RequestResult
    data class Error(val throwable: Throwable): RequestResult
}