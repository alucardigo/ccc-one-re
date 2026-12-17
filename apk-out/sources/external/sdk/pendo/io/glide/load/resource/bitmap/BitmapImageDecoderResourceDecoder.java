package external.sdk.pendo.io.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.google.android.gms.common.util.zzc$$ExternalSyntheticApiModelOutline0;
import external.sdk.pendo.io.glide.load.Options;
import external.sdk.pendo.io.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import java.io.IOException;
import sdk.pendo.io.e.i;

/* JADX INFO: loaded from: classes9.dex */
public final class BitmapImageDecoderResourceDecoder implements i<ImageDecoder.Source, Bitmap> {
    private static final String TAG = "BitmapImageDecoder";
    private final sdk.pendo.io.i.b bitmapPool = new BitmapPoolAdapter();

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    public sdk.pendo.io.h.c<Bitmap> decode2(ImageDecoder.Source source, int i, int i2, Options options) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new sdk.pendo.io.m.a(i, i2, options));
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new BitmapResource(bitmapDecodeBitmap, this.bitmapPool);
    }

    /* JADX INFO: renamed from: handles, reason: avoid collision after fix types in other method */
    public boolean handles2(ImageDecoder.Source source, Options options) {
        return true;
    }

    @Override // sdk.pendo.io.e.i
    public /* bridge */ /* synthetic */ sdk.pendo.io.h.c<Bitmap> decode(ImageDecoder.Source source, int i, int i2, Options options) {
        return decode2(zzc$$ExternalSyntheticApiModelOutline0.m11615m((Object) source), i, i2, options);
    }

    @Override // sdk.pendo.io.e.i
    public /* bridge */ /* synthetic */ boolean handles(ImageDecoder.Source source, Options options) {
        return handles2(zzc$$ExternalSyntheticApiModelOutline0.m11615m((Object) source), options);
    }
}
