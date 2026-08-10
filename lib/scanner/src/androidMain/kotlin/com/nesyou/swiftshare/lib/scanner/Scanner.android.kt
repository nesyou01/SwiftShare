package com.nesyou.swiftshare.lib.scanner

import androidx.camera.compose.CameraXViewfinder
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.core.SurfaceRequest
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import org.publicvalue.multiplatform.qrcode.CameraPosition

@Composable
actual fun QRScanner(
    modifier: Modifier,
    onScanned: (String) -> Boolean,
    cameraPosition: CameraPosition
) {
    CameraView(modifier, onScanned, cameraPosition)
}

@Composable
private fun CameraView(
    modifier: Modifier = Modifier,
    onScanned: (String) -> Boolean,
    cameraPosition: CameraPosition,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val surfaceRequest = remember { mutableStateOf<SurfaceRequest?>(null) }

    val preview = remember {
        Preview.Builder().build()
    }

    val cameraProviderFuture = remember {
        ProcessCameraProvider.getInstance(context)
    }

    LaunchedEffect(Unit) {
        preview.setSurfaceProvider { request ->
            surfaceRequest.value = request
        }

        val imageAnalysis = ImageAnalysis.Builder()
            .build()
            .apply {
                setAnalyzer(
                    ContextCompat.getMainExecutor(context),
                    QRAnalyzer(onScanned)
                )
            }

        cameraProviderFuture.addListener(
            {
                val cameraProvider = cameraProviderFuture.get()

                cameraProvider.unbindAll()

                cameraProvider.bindToLifecycle(
                    lifecycleOwner,
                    cameraPosition.toSelector(),
                    preview,
                    imageAnalysis
                )
            },
            ContextCompat.getMainExecutor(context)
        )
    }

    surfaceRequest.value?.let { request ->
        CameraXViewfinder(
            surfaceRequest = request,
            modifier = modifier
        )
    }
}

fun CameraPosition.toSelector() = when (this) {
    CameraPosition.FRONT -> CameraSelector.DEFAULT_FRONT_CAMERA
    CameraPosition.BACK -> CameraSelector.DEFAULT_BACK_CAMERA
}
