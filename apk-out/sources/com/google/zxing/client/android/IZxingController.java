package com.google.zxing.client.android;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ZxingController.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH&J\b\u0010\r\u001a\u00020\fH&J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/google/zxing/client/android/IZxingController;", "", "decodeImage", "Lcom/google/zxing/client/android/DecodeResult;", "imageBuffer", "", "width", "", "height", "onDecoding", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "clearBarcodeFormats", "addBarcodeFormat", "format", "Lcom/google/zxing/BarcodeFormat;", "FrameworkZxing"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IZxingController {
    void addBarcodeFormat(BarcodeFormat format);

    void clearBarcodeFormats();

    DecodeResult decodeImage(byte[] imageBuffer, int width, int height, Function1<? super Bitmap, Unit> onDecoding);
}
