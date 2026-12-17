package com.google.zxing.client.android;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZxingController.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001dH\u0016J\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060%H\u0002J\b\u0010&\u001a\u00020\u001fH\u0016J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0006H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/google/zxing/client/android/ZxingController;", "Lcom/google/zxing/client/android/IZxingController;", "<init>", "()V", "barcodeFormats", "Ljava/util/ArrayList;", "Lcom/google/zxing/BarcodeFormat;", "getBarcodeFormats", "()Ljava/util/ArrayList;", "decoder", "Lcom/google/zxing/client/android/Decoder;", "getDecoder", "()Lcom/google/zxing/client/android/Decoder;", "setDecoder", "(Lcom/google/zxing/client/android/Decoder;)V", "cropFrame", "Landroid/graphics/Rect;", "getCropFrame", "()Landroid/graphics/Rect;", "setCropFrame", "(Landroid/graphics/Rect;)V", "decodeImage", "Lcom/google/zxing/client/android/DecodeResult;", "imageBuffer", "", "width", "", "height", "onDecoding", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "getHints", "Ljava/util/EnumMap;", "Lcom/google/zxing/DecodeHintType;", "", "decodeFormats", "", "clearBarcodeFormats", "addBarcodeFormat", "format", "FrameworkZxing"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ZxingController implements IZxingController {
    private final ArrayList<BarcodeFormat> barcodeFormats = new ArrayList<>();
    private Rect cropFrame;
    private Decoder decoder;

    public final ArrayList<BarcodeFormat> getBarcodeFormats() {
        return this.barcodeFormats;
    }

    public final Decoder getDecoder() {
        return this.decoder;
    }

    public final void setDecoder(Decoder decoder) {
        this.decoder = decoder;
    }

    public final Rect getCropFrame() {
        return this.cropFrame;
    }

    public final void setCropFrame(Rect rect) {
        this.cropFrame = rect;
    }

    @Override // com.google.zxing.client.android.IZxingController
    public DecodeResult decodeImage(byte[] imageBuffer, int width, int height, Function1<? super Bitmap, Unit> onDecoding) {
        Intrinsics.checkNotNullParameter(imageBuffer, "imageBuffer");
        if (this.decoder == null) {
            this.decoder = new Decoder();
        }
        Decoder decoder = this.decoder;
        if (decoder == null) {
            return null;
        }
        decoder.setCropBounds(this.cropFrame);
        decoder.setBufferSize(new Point(width, height));
        decoder.setHints(getHints(this.barcodeFormats));
        DecodeResult decodeResultDecodeImage = decoder.decodeImage(imageBuffer, onDecoding);
        if (decodeResultDecodeImage != null) {
            return decodeResultDecodeImage;
        }
        return null;
    }

    private final EnumMap<DecodeHintType, Object> getHints(List<? extends BarcodeFormat> decodeFormats) {
        EnumMap<DecodeHintType, Object> enumMap = new EnumMap<>(DecodeHintType.class);
        EnumMap<DecodeHintType, Object> enumMap2 = enumMap;
        enumMap2.put(DecodeHintType.TRY_HARDER, true);
        enumMap2.put(DecodeHintType.POSSIBLE_FORMATS, decodeFormats);
        return enumMap;
    }

    @Override // com.google.zxing.client.android.IZxingController
    public void clearBarcodeFormats() {
        this.barcodeFormats.clear();
    }

    @Override // com.google.zxing.client.android.IZxingController
    public void addBarcodeFormat(BarcodeFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (this.barcodeFormats.contains(format)) {
            return;
        }
        this.barcodeFormats.add(format);
    }
}
