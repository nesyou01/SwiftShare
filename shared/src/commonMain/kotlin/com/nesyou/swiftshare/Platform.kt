package com.nesyou.swiftshare

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform