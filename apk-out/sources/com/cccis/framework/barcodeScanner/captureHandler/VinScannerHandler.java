package com.cccis.framework.barcodeScanner.captureHandler;

import android.graphics.Bitmap;
import com.cccis.framework.barcodeScanner.VinValidator;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentType;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScannerHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J(\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J+\u0010)\u001a\u00020\"\"\u0004\b\u0000\u0010*2\u0006\u0010+\u001a\u0002H*2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\bH\u0016¢\u0006\u0002\u0010/J\u0018\u00100\u001a\u00020\"2\u0006\u00101\u001a\u0002022\u0006\u0010,\u001a\u00020-H\u0016J\u001f\u00103\u001a\u00020\"2\u0006\u00104\u001a\u0002052\u0006\u0010\t\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u00020\u001c8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00069"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/VinScannerHandler;", "Lcom/cccis/framework/core/android/videoCapture/camera/IVideoCaptureHandler;", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "orientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "<init>", "(Lcom/cccis/framework/core/android/device/IDeviceOrientationService;)V", "isVinCaptured", "", "frameCount", "", "processingStartTime", "Ljava/util/Date;", "ocrHandler", "Lcom/cccis/framework/barcodeScanner/captureHandler/OCRHandler;", "getOcrHandler", "()Lcom/cccis/framework/barcodeScanner/captureHandler/OCRHandler;", "zxingHandler", "Lcom/cccis/framework/barcodeScanner/captureHandler/ZxingHandler;", "getZxingHandler", "()Lcom/cccis/framework/barcodeScanner/captureHandler/ZxingHandler;", "delegate", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVinScannerCaptureHandlerDelegate;", "getDelegate", "()Lcom/cccis/framework/barcodeScanner/captureHandler/IVinScannerCaptureHandlerDelegate;", "setDelegate", "(Lcom/cccis/framework/barcodeScanner/captureHandler/IVinScannerCaptureHandlerDelegate;)V", "captureTimeSeconds", "", "getCaptureTimeSeconds", "()D", "setCaptureTimeSeconds", "(D)V", "end", "", "reset", "onFrameReady", "videoBuffer", "", "width", "height", "onDataCaptured", "TData", "result", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "didCorrectOCR", "(Ljava/lang/Object;Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;Z)V", "onDataCaptureFailed", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onProcessingFrame", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "Lkotlin/UInt;", "onProcessingFrame-Qn1smSk", "(Landroid/graphics/Bitmap;I)V", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScannerHandler implements IVideoCaptureHandler, IVideoCaptureHandlerDelegate {
    private double captureTimeSeconds;
    private IVinScannerCaptureHandlerDelegate delegate;
    private int frameCount;
    private boolean isVinCaptured;
    private final OCRHandler ocrHandler;
    private final IDeviceOrientationService orientationService;
    private Date processingStartTime;
    private final ZxingHandler zxingHandler;

    public VinScannerHandler(IDeviceOrientationService orientationService) {
        Intrinsics.checkNotNullParameter(orientationService, "orientationService");
        this.orientationService = orientationService;
        OCRHandler oCRHandler = new OCRHandler(orientationService);
        this.ocrHandler = oCRHandler;
        ZxingHandler zxingHandler = new ZxingHandler();
        this.zxingHandler = zxingHandler;
        VinScannerHandler vinScannerHandler = this;
        zxingHandler.setDelegate(vinScannerHandler);
        oCRHandler.setDelegate(vinScannerHandler);
        oCRHandler.setRotationEnabled(true);
    }

    public final OCRHandler getOcrHandler() {
        return this.ocrHandler;
    }

    public final ZxingHandler getZxingHandler() {
        return this.zxingHandler;
    }

    public final IVinScannerCaptureHandlerDelegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(IVinScannerCaptureHandlerDelegate iVinScannerCaptureHandlerDelegate) {
        this.delegate = iVinScannerCaptureHandlerDelegate;
    }

    public final void setCaptureTimeSeconds(double d) {
        this.captureTimeSeconds = d;
    }

    public final double getCaptureTimeSeconds() {
        if (this.processingStartTime == null) {
            return 0.0d;
        }
        Date date = new Date();
        Date date2 = this.processingStartTime;
        Intrinsics.checkNotNull(date2);
        return DateTimeUtil.millisBetween(date, date2) / 1000;
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void end() {
        this.zxingHandler.end();
        this.ocrHandler.end();
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void reset() {
        this.processingStartTime = new Date();
        this.frameCount = 0;
        this.isVinCaptured = false;
        this.ocrHandler.reset();
        this.zxingHandler.reset();
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void onFrameReady(byte[] videoBuffer, int width, int height, int frameCount) {
        Intrinsics.checkNotNullParameter(videoBuffer, "videoBuffer");
        if (this.isVinCaptured) {
            return;
        }
        this.frameCount = frameCount;
        this.zxingHandler.onFrameReady(videoBuffer, width, height, frameCount);
        if (frameCount % 5 == 0) {
            this.ocrHandler.onFrameReady(videoBuffer, width, height, frameCount);
        }
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate
    public <TData> void onDataCaptured(TData result, final DataCaptureSource captureSource, boolean didCorrectOCR) {
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        if (this.isVinCaptured) {
            return;
        }
        VinScanDecodeResult.Companion companion = VinScanDecodeResult.INSTANCE;
        Intrinsics.checkNotNull(result, "null cannot be cast to non-null type kotlin.Any");
        final VinScanDecodeResult vinScanDecodeResultCreateInstance = companion.createInstance(result, captureSource, didCorrectOCR);
        if (vinScanDecodeResultCreateInstance == null) {
            return;
        }
        String str = vinScanDecodeResultCreateInstance.vin;
        System.out.print((Object) ("**** Found a VIN: " + str + " using " + captureSource + " ****"));
        vinScanDecodeResultCreateInstance.setTotalFramesProcessed(this.frameCount);
        vinScanDecodeResultCreateInstance.interfaceOrientation = this.orientationService.getDeviceOrientation();
        vinScanDecodeResultCreateInstance.setCaptureTimeSec(getCaptureTimeSeconds());
        VinValidator.Companion companion2 = VinValidator.INSTANCE;
        String text = vinScanDecodeResultCreateInstance.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        companion2.validate(str, text, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.VinScannerHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VinScannerHandler.onDataCaptured$lambda$0(this.f$0, vinScanDecodeResultCreateInstance, captureSource, (String) obj);
            }
        }, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.VinScannerHandler$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VinScannerHandler.onDataCaptured$lambda$1(vinScanDecodeResultCreateInstance, this, captureSource, (Throwable) obj);
            }
        });
    }

    static final Unit onDataCaptured$lambda$0(VinScannerHandler vinScannerHandler, VinScanDecodeResult vinScanDecodeResult, DataCaptureSource dataCaptureSource, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        vinScannerHandler.isVinCaptured = true;
        IVinScannerCaptureHandlerDelegate iVinScannerCaptureHandlerDelegate = vinScannerHandler.delegate;
        if (iVinScannerCaptureHandlerDelegate != null) {
            iVinScannerCaptureHandlerDelegate.onVinCaptured(vinScanDecodeResult, dataCaptureSource);
        }
        return Unit.INSTANCE;
    }

    static final Unit onDataCaptured$lambda$1(VinScanDecodeResult vinScanDecodeResult, VinScannerHandler vinScannerHandler, DataCaptureSource dataCaptureSource, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        vinScanDecodeResult.lastError = it;
        IVinScannerCaptureHandlerDelegate iVinScannerCaptureHandlerDelegate = vinScannerHandler.delegate;
        if (iVinScannerCaptureHandlerDelegate != null) {
            iVinScannerCaptureHandlerDelegate.onVinCaptureFailed(it, dataCaptureSource);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate
    public void onDataCaptureFailed(Throwable error, DataCaptureSource captureSource) {
        IVinScannerCaptureHandlerDelegate iVinScannerCaptureHandlerDelegate;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        if (this.isVinCaptured || (iVinScannerCaptureHandlerDelegate = this.delegate) == null) {
            return;
        }
        iVinScannerCaptureHandlerDelegate.onVinCaptureFailed(error, captureSource);
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate
    /* JADX INFO: renamed from: onProcessingFrame-Qn1smSk */
    public void mo10990onProcessingFrameQn1smSk(Bitmap image, int frameCount) {
        Intrinsics.checkNotNullParameter(image, "image");
        IVinScannerCaptureHandlerDelegate iVinScannerCaptureHandlerDelegate = this.delegate;
        if (iVinScannerCaptureHandlerDelegate != null) {
            iVinScannerCaptureHandlerDelegate.mo11064onProcessingFrameQn1smSk(image, frameCount);
        }
    }
}
