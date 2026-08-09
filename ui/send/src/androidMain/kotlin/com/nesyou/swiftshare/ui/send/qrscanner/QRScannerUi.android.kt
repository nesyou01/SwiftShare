package com.nesyou.swiftshare.ui.send.qrscanner

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import qrgenerator.AppContext

@Composable
actual fun test() {
val context = LocalContext.current
    AppContext.apply { set(context) }

}