package com.google.zxing.client.android;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import io.ktor.http.ContentType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Decoder.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J(\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0002J8\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001dH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/google/zxing/client/android/Decoder;", "Lcom/google/zxing/client/android/IDecoder;", "<init>", "()V", "cropBounds", "Landroid/graphics/Rect;", "getCropBounds", "()Landroid/graphics/Rect;", "setCropBounds", "(Landroid/graphics/Rect;)V", "bufferSize", "Landroid/graphics/Point;", "getBufferSize", "()Landroid/graphics/Point;", "setBufferSize", "(Landroid/graphics/Point;)V", "multiFormatReader", "Lcom/google/zxing/MultiFormatReader;", "setHints", "", "hints", "", "Lcom/google/zxing/DecodeHintType;", "", "decodeImage", "Lcom/google/zxing/client/android/DecodeResult;", ContentType.Image.TYPE, "", "onDecoding", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "createThumbnail", "source", "Lcom/google/zxing/PlanarYUVLuminanceSource;", "decode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "width", "", "height", "FrameworkZxing"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Decoder implements IDecoder {
    private Point bufferSize;
    private Rect cropBounds;
    private final MultiFormatReader multiFormatReader = new MultiFormatReader();

    public final Rect getCropBounds() {
        return this.cropBounds;
    }

    public final void setCropBounds(Rect rect) {
        this.cropBounds = rect;
    }

    public final Point getBufferSize() {
        return this.bufferSize;
    }

    public final void setBufferSize(Point point) {
        this.bufferSize = point;
    }

    public final void setHints(Map<DecodeHintType, ? extends Object> hints) {
        Intrinsics.checkNotNullParameter(hints, "hints");
        this.multiFormatReader.setHints(hints);
    }

    @Override // com.google.zxing.client.android.IDecoder
    public DecodeResult decodeImage(byte[] image, Function1<? super Bitmap, Unit> onDecoding) {
        Intrinsics.checkNotNullParameter(image, "image");
        Point point = this.bufferSize;
        if (point != null) {
            return decode(image, point.x, point.y, onDecoding);
        }
        return null;
    }

    private final Bitmap createThumbnail(PlanarYUVLuminanceSource source) {
        int[] iArrRenderThumbnail = source.renderThumbnail();
        int thumbnailWidth = source.getThumbnailWidth();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrRenderThumbnail, 0, thumbnailWidth, thumbnailWidth, source.getThumbnailHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final DecodeResult decode(byte[] data, int width, int height, Function1<? super Bitmap, Unit> onDecoding) {
        int i;
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Rect rect = this.cropBounds;
        if (rect == null) {
            i = width;
            i2 = height;
            rect = new Rect(0, 0, i, i2);
        } else {
            i = width;
            i2 = height;
        }
        PlanarYUVLuminanceSource planarYUVLuminanceSource = new PlanarYUVLuminanceSource(data, i, i2, rect.left, rect.top, rect.width(), rect.height(), false);
        try {
            Result resultDecodeWithState = this.multiFormatReader.decodeWithState(new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSource)));
            if (resultDecodeWithState != null) {
                Log.d("ContentValues", "Found barcode in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                String text = resultDecodeWithState.getText();
                if (resultDecodeWithState.getBarcodeFormat() == BarcodeFormat.CODE_39) {
                    Intrinsics.checkNotNull(text);
                    if (StringsKt.startsWith$default(text, "I", false, 2, (Object) null) && text.length() > 2) {
                        Intrinsics.checkNotNull(text);
                        text = text.substring(1);
                        Intrinsics.checkNotNullExpressionValue(text, "substring(...)");
                    }
                }
                DecodeResult decodeResult = new DecodeResult(text, resultDecodeWithState.getBarcodeFormat());
                decodeResult.barcodeImage = createThumbnail(planarYUVLuminanceSource);
                return decodeResult;
            }
        } catch (ReaderException unused) {
        } finally {
            this.multiFormatReader.reset();
        }
        return null;
    }
}
