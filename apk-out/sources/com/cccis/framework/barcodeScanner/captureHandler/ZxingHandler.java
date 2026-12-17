package com.cccis.framework.barcodeScanner.captureHandler;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.android.DecodeResult;
import com.google.zxing.client.android.ZxingController;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZxingHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J(\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/ZxingHandler;", "Lcom/cccis/framework/core/android/videoCapture/camera/IVideoCaptureHandler;", "<init>", "()V", "zxingController", "Lcom/google/zxing/client/android/ZxingController;", "getZxingController", "()Lcom/google/zxing/client/android/ZxingController;", "delegate", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "getDelegate", "()Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "setDelegate", "(Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;)V", "configureZxing", "", "cropFrame", "Landroid/graphics/Rect;", "barcodeFormats", "", "Lcom/google/zxing/BarcodeFormat;", "reset", "end", "onFrameReady", "videoBuffer", "", "width", "", "height", "frameCount", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ZxingHandler implements IVideoCaptureHandler {
    private IVideoCaptureHandlerDelegate delegate;
    private final ZxingController zxingController = new ZxingController();

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void end() {
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void reset() {
    }

    public final ZxingController getZxingController() {
        return this.zxingController;
    }

    public final IVideoCaptureHandlerDelegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(IVideoCaptureHandlerDelegate iVideoCaptureHandlerDelegate) {
        this.delegate = iVideoCaptureHandlerDelegate;
    }

    public final void configureZxing(Rect cropFrame, List<? extends BarcodeFormat> barcodeFormats) {
        Intrinsics.checkNotNullParameter(barcodeFormats, "barcodeFormats");
        this.zxingController.setCropFrame(cropFrame);
        this.zxingController.clearBarcodeFormats();
        Iterator<T> it = barcodeFormats.iterator();
        while (it.hasNext()) {
            this.zxingController.addBarcodeFormat((BarcodeFormat) it.next());
        }
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void onFrameReady(byte[] videoBuffer, int width, int height, final int frameCount) {
        Intrinsics.checkNotNullParameter(videoBuffer, "videoBuffer");
        try {
            final DecodeResult decodeResultDecodeImage = this.zxingController.decodeImage(videoBuffer, width, height, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.ZxingHandler$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZxingHandler.onFrameReady$lambda$0(this.f$0, frameCount, (Bitmap) obj);
                }
            });
            if (decodeResultDecodeImage != null) {
                decodeResultDecodeImage.barcodeImage = ImageUtil.convertYUVPixelsToBitmap(videoBuffer, width, height);
                UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.barcodeScanner.captureHandler.ZxingHandler$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZxingHandler.onFrameReady$lambda$1$0(this.f$0, decodeResultDecodeImage);
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
        }
    }

    static final Unit onFrameReady$lambda$0(ZxingHandler zxingHandler, int i, Bitmap processingBitmap) {
        Intrinsics.checkNotNullParameter(processingBitmap, "processingBitmap");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFrameReady$lambda$1$0(ZxingHandler zxingHandler, DecodeResult decodeResult) {
        IVideoCaptureHandlerDelegate iVideoCaptureHandlerDelegate = zxingHandler.delegate;
        if (iVideoCaptureHandlerDelegate != null) {
            iVideoCaptureHandlerDelegate.onDataCaptured(decodeResult, DataCaptureSource.BarcodeReader, false);
        }
    }
}
