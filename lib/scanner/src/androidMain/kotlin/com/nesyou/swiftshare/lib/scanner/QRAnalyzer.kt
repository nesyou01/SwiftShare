package com.nesyou.swiftshare.lib.scanner

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import java.util.concurrent.atomic.AtomicBoolean

class QRAnalyzer(
    private val onScanned: (String) -> Boolean
) : ImageAnalysis.Analyzer {

    private val options = BarcodeScannerOptions.Builder()
        .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
        .build()

    private val scanner = BarcodeScanning.getClient(options)

    private val isProcessing = AtomicBoolean(false)
    private val hasScanned = AtomicBoolean(false)

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        if (hasScanned.get() || !isProcessing.compareAndSet(false, true)) {
            imageProxy.close()
            return
        }

        val image = imageProxy.image ?: run {
            imageProxy.close()
            isProcessing.set(false)
            return
        }

        scanner.process(
            InputImage.fromMediaImage(image, imageProxy.imageInfo.rotationDegrees)
        ).addOnSuccessListener { barcodes ->
            barcodes
                .firstNotNullOfOrNull { it.rawValue }
                ?.let {
                    if (hasScanned.compareAndSet(false, true)) {
                        onScanned(it)
                        scanner.close()
                    }
                }
        }.addOnCompleteListener {
            imageProxy.close()
            isProcessing.set(false)
        }
    }
}