package com.nesyou.swiftshare.common.domain.utils

object FileUtils {
    private val units = listOf("KB", "MB", "GB", "TB", "PB")


    fun formatBytes(bytes: Long): String {
        if (bytes < 1000) return "$bytes B"

        var value = bytes
        var unitIndex = -1

        while (value >= 1000 && unitIndex < units.lastIndex) {
            value /= 1000
            unitIndex++
        }

        val rounded = (value * 10).toInt() / 10
        return "$rounded ${units[unitIndex]}"
    }

}