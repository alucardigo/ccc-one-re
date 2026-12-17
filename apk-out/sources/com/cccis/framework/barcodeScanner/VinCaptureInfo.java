package com.cccis.framework.barcodeScanner;

import android.graphics.Bitmap;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.core.android.device.DeviceOrientation;
import com.google.zxing.BarcodeFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinCaptureInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "", "vin", "", "barcodeData", "barcodeFormat", "Lcom/google/zxing/BarcodeFormat;", "captureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "vinImage", "Landroid/graphics/Bitmap;", "deviceOrientation", "Lcom/cccis/framework/core/android/device/DeviceOrientation;", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/zxing/BarcodeFormat;Lcom/cccis/framework/barcodeScanner/VinCaptureMode;Landroid/graphics/Bitmap;Lcom/cccis/framework/core/android/device/DeviceOrientation;Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;)V", "getVin", "()Ljava/lang/String;", "setVin", "(Ljava/lang/String;)V", "getBarcodeData", "getBarcodeFormat", "()Lcom/google/zxing/BarcodeFormat;", "getCaptureMode", "()Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "getVinImage", "()Landroid/graphics/Bitmap;", "setVinImage", "(Landroid/graphics/Bitmap;)V", "getDeviceOrientation", "()Lcom/cccis/framework/core/android/device/DeviceOrientation;", "getCaptureSource", "()Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class VinCaptureInfo {
    private final String barcodeData;
    private final BarcodeFormat barcodeFormat;
    private final VinCaptureMode captureMode;
    private final DataCaptureSource captureSource;
    private final DeviceOrientation deviceOrientation;
    private String vin;
    private Bitmap vinImage;

    public VinCaptureInfo(String vin, String str, BarcodeFormat barcodeFormat, VinCaptureMode captureMode, Bitmap bitmap, DeviceOrientation deviceOrientation, DataCaptureSource dataCaptureSource) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(captureMode, "captureMode");
        Intrinsics.checkNotNullParameter(deviceOrientation, "deviceOrientation");
        this.vin = vin;
        this.barcodeData = str;
        this.barcodeFormat = barcodeFormat;
        this.captureMode = captureMode;
        this.vinImage = bitmap;
        this.deviceOrientation = deviceOrientation;
        this.captureSource = dataCaptureSource;
    }

    public /* synthetic */ VinCaptureInfo(String str, String str2, BarcodeFormat barcodeFormat, VinCaptureMode vinCaptureMode, Bitmap bitmap, DeviceOrientation deviceOrientation, DataCaptureSource dataCaptureSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, barcodeFormat, vinCaptureMode, bitmap, deviceOrientation, dataCaptureSource);
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vin = str;
    }

    public final String getBarcodeData() {
        return this.barcodeData;
    }

    public final BarcodeFormat getBarcodeFormat() {
        return this.barcodeFormat;
    }

    public final VinCaptureMode getCaptureMode() {
        return this.captureMode;
    }

    public final Bitmap getVinImage() {
        return this.vinImage;
    }

    public final void setVinImage(Bitmap bitmap) {
        this.vinImage = bitmap;
    }

    public final DeviceOrientation getDeviceOrientation() {
        return this.deviceOrientation;
    }

    public final DataCaptureSource getCaptureSource() {
        return this.captureSource;
    }
}
