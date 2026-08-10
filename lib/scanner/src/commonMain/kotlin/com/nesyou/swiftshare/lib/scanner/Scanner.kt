package com.nesyou.swiftshare.lib.scanner

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.publicvalue.multiplatform.qrcode.CameraPosition


@Composable
expect fun QRScanner(
    modifier: Modifier = Modifier,
    onScanned: (String) -> Boolean,
    cameraPosition: CameraPosition = CameraPosition.BACK,
)

