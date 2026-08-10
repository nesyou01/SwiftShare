package com.nesyou.swiftshare.lib.scanner

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.publicvalue.multiplatform.qrcode.CameraPosition

@Composable
actual fun QRScanner(
    modifier: Modifier,
    onScanned: (String) -> Boolean,
    cameraPosition: CameraPosition
) {
}