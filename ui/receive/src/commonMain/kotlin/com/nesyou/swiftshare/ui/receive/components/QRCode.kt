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
import io.github.alexzhirkevich.qrose.options.QrBallShape
import io.github.alexzhirkevich.qrose.options.QrBrush
import io.github.alexzhirkevich.qrose.options.QrFrameShape
import io.github.alexzhirkevich.qrose.options.circle
import io.github.alexzhirkevich.qrose.options.roundCorners
import io.github.alexzhirkevich.qrose.options.solid
import io.github.alexzhirkevich.qrose.rememberQrCodePainter

@Composable
fun QRCode(modifier: Modifier = Modifier, qrData: String?) {
    val qrcodePainter = qrData?.let {
        rememberQrCodePainter(
            data = it,
            ballShape = QrBallShape.circle(),
            frameShape = QrFrameShape.roundCorners(.25f),
            darkBrush = QrBrush.solid(MaterialTheme.colorScheme.onSurface)
        )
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