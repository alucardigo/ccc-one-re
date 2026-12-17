package com.cccis.framework.barcodeScanner.captureHandler;

import android.graphics.Bitmap;
import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: VinScannerHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "", "onDataCaptured", "", "TData", "result", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "didCorrectOCR", "", "(Ljava/lang/Object;Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;Z)V", "onDataCaptureFailed", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onProcessingFrame", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "frameCount", "Lkotlin/UInt;", "onProcessingFrame-Qn1smSk", "(Landroid/graphics/Bitmap;I)V", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVideoCaptureHandlerDelegate {
    void onDataCaptureFailed(Throwable error, DataCaptureSource captureSource);

    <TData> void onDataCaptured(TData result, DataCaptureSource captureSource, boolean didCorrectOCR);

    /* JADX INFO: renamed from: onProcessingFrame-Qn1smSk */
    void mo10990onProcessingFrameQn1smSk(Bitmap image, int frameCount);
}
