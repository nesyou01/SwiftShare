package com.nesyou.swiftshare.ui.receive.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import qrgenerator.qrkitpainter.QrKitBrush
import qrgenerator.qrkitpainter.QrKitColors
import qrgenerator.qrkitpainter.rememberQrKitPainter
import qrgenerator.qrkitpainter.solidBrush

@Composable
fun QRCode(modifier: Modifier = Modifier, qrData: String?) {
    val darkColor = MaterialTheme.colorScheme.onSurface
    val qrcodePainter = qrData?.let {
        rememberQrKitPainter(data = it) {
            colors = QrKitColors(
                darkBrush = QrKitBrush.solidBrush(darkColor)
            )
        }
    }

    Card(
        modifier = modifier
            .widthIn(max = 300.dp)
            .fillMaxWidth()
            .aspectRatio(1f),
    ) {
        Box(
            modifier = Modifier.padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
            ) {
                if (qrcodePainter != null) {
                    Image(
                        painter = qrcodePainter,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize(),
                    )
                }
            }
        }
    }
}