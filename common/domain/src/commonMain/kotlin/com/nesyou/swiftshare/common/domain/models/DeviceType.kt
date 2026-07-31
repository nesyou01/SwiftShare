package com.nesyou.swiftshare.common.domain.models

import kotlin.jvm.JvmInline

@JvmInline
value class DeviceType(val value: Int) {


    companion object {

        val ANDROID = DeviceType(1)
        val UNKNOWN = DeviceType(3)
        val IOS = DeviceType(2)


        fun from(value: Int) =
            when (value) {
                ANDROID.value -> ANDROID
                IOS.value -> IOS
                else -> UNKNOWN
            }

    }


}