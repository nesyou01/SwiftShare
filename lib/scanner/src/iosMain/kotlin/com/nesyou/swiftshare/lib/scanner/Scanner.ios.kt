package com.nesyou.swiftshare.lib.scanner

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.CValue
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCObjectVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.cValue
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import org.publicvalue.multiplatform.qrcode.CameraPosition
import platform.AVFoundation.AVCaptureConnection
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVCaptureDeviceInput
import platform.AVFoundation.AVCaptureMetadataOutput
import platform.AVFoundation.AVCaptureMetadataOutputObjectsDelegateProtocol
import platform.AVFoundation.AVCaptureOutput
import platform.AVFoundation.AVCaptureSession
import platform.AVFoundation.AVCaptureVideoOrientationLandscapeLeft
import platform.AVFoundation.AVCaptureVideoOrientationLandscapeRight
import platform.AVFoundation.AVCaptureVideoOrientationPortrait
import platform.AVFoundation.AVCaptureVideoOrientationPortraitUpsideDown
import platform.AVFoundation.AVCaptureVideoPreviewLayer
import platform.AVFoundation.AVLayerVideoGravityResizeAspectFill
import platform.AVFoundation.AVMetadataMachineReadableCodeObject
import platform.AVFoundation.AVMetadataObjectType
import platform.AVFoundation.AVMetadataObjectTypeQRCode
import platform.CoreGraphics.CGRect
import platform.CoreGraphics.CGRectZero
import platform.Foundation.NSError
import platform.QuartzCore.CALayer
import platform.QuartzCore.CATransaction
import platform.QuartzCore.kCATransactionDisableActions
import platform.UIKit.UIDevice
import platform.UIKit.UIDeviceOrientation
import platform.UIKit.UIView
import platform.darwin.NSObject
import platform.darwin.dispatch_get_main_queue

@Composable
actual fun QRScanner(
    modifier: Modifier,
    onScanned: (String) -> Boolean,
    cameraPosition: CameraPosition
) {

    UiQRScannerView(
        modifier = modifier,
        onScanned = {
            onScanned(it)
        },
        cameraPosition = cameraPosition,
    )
}

@Composable
@OptIn(ExperimentalForeignApi::class)
private fun UiQRScannerView(
    modifier: Modifier = Modifier,
    cameraPosition: CameraPosition,
    onScanned: (String) -> Boolean
) {
    val coordinator = remember {
        ScannerCameraCoordinator(
            onScanned = onScanned,
            cameraPosition = cameraPosition
        )
    }

    DisposableEffect(coordinator) {
        val orientationListener = OrientationListener { orientation ->
            coordinator.setCurrentOrientation(orientation)
        }

        orientationListener.register()

        onDispose {
            orientationListener.unregister()
            coordinator.stop()
        }
    }

    UIKitView(
        modifier = modifier,
        factory = {
            ScannerPreviewView(coordinator).also { view ->
                coordinator.prepare(
                    layer = view.layer,
                    allowedMetadataTypes = listOf(AVMetadataObjectTypeQRCode),
                )
            }
        }
    )
}

@OptIn(ExperimentalForeignApi::class)
class ScannerPreviewView(
    private val coordinator: ScannerCameraCoordinator,
) : UIView(frame = cValue { CGRectZero }) {

    override fun layoutSubviews() {
        super.layoutSubviews()

        CATransaction.begin()
        CATransaction.setValue(
            true,
            kCATransactionDisableActions,
        )

        coordinator.setFrame(bounds)

        CATransaction.commit()
    }
}

@OptIn(ExperimentalForeignApi::class)
class ScannerCameraCoordinator(
    private val onScanned: (String) -> Boolean,
    private val cameraPosition: CameraPosition,
) : NSObject(), AVCaptureMetadataOutputObjectsDelegateProtocol {

    private var previewLayer: AVCaptureVideoPreviewLayer? = null
    private var captureSession: AVCaptureSession? = null

    @OptIn(BetaInteropApi::class)
    fun prepare(
        layer: CALayer,
        allowedMetadataTypes: List<AVMetadataObjectType>,
    ) {
        if (captureSession != null) return

        val session = AVCaptureSession()
        val device = AVCaptureDevice.getDevice(cameraPosition) ?: return

        val videoInput = memScoped {
            val error = alloc<ObjCObjectVar<NSError?>>()
            AVCaptureDeviceInput(
                device = device,
                error = error.ptr,
            ).takeIf { error.value == null }
        }

        if (videoInput == null || !session.canAddInput(videoInput))
            return


        session.addInput(videoInput)

        val metadataOutput = AVCaptureMetadataOutput()

        if (!session.canAddOutput(metadataOutput))
            return

        session.addOutput(metadataOutput)

        metadataOutput.setMetadataObjectsDelegate(this, queue = dispatch_get_main_queue())
        metadataOutput.metadataObjectTypes = allowedMetadataTypes

        previewLayer = AVCaptureVideoPreviewLayer(session = session).apply {
            frame = layer.bounds
            videoGravity = AVLayerVideoGravityResizeAspectFill
            layer.addSublayer(this)
        }

        captureSession = session

        session.startRunning()
    }

    fun stop() {
        captureSession?.stopRunning()
    }

    fun setCurrentOrientation(orientation: UIDeviceOrientation) {
        val videoOrientation = when (orientation) {
            UIDeviceOrientation.UIDeviceOrientationLandscapeLeft ->
                AVCaptureVideoOrientationLandscapeRight

            UIDeviceOrientation.UIDeviceOrientationLandscapeRight ->
                AVCaptureVideoOrientationLandscapeLeft

            UIDeviceOrientation.UIDeviceOrientationPortrait ->
                AVCaptureVideoOrientationPortrait

            UIDeviceOrientation.UIDeviceOrientationPortraitUpsideDown ->
                AVCaptureVideoOrientationPortraitUpsideDown

            else ->
                AVCaptureVideoOrientationPortrait
        }

        previewLayer?.connection?.videoOrientation = videoOrientation
    }

    override fun captureOutput(
        output: AVCaptureOutput,
        didOutputMetadataObjects: List<*>,
        fromConnection: AVCaptureConnection,
    ) {
        val code = didOutputMetadataObjects
            .firstOrNull()
            ?.let { it as? AVMetadataMachineReadableCodeObject }
            ?.stringValue
            ?: return

        onFound(code)
    }

    private fun onFound(code: String) {
        if (onScanned(code)) {
            stop()
        }
    }

    fun setFrame(frame: CValue<CGRect>) {
        previewLayer?.frame = frame
        setCurrentOrientation(UIDevice.currentDevice.orientation)
    }
}