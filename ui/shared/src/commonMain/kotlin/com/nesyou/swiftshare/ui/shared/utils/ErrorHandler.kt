package com.nesyou.swiftshare.ui.shared.utils

import com.nesyou.swiftshare.common.resources.Res
import com.nesyou.swiftshare.common.resources.something_went_wrong
import org.jetbrains.compose.resources.StringResource

fun Throwable.localizedMessage(): StringResource =
    when (this) {
        else -> Res.string.something_went_wrong
    }