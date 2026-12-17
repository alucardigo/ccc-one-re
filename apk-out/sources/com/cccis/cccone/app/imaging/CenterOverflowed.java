package com.cccis.cccone.app.imaging;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import com.cccis.cccone.app.core.GlideUtilKt;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: CenterOverflowed.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/imaging/CenterOverflowed;", "Lcom/bumptech/glide/load/resource/bitmap/FitCenter;", "<init>", "()V", "transform", "Landroid/graphics/Bitmap;", "pool", "Lcom/bumptech/glide/load/engine/bitmap_recycle/BitmapPool;", "toTransform", "outWidth", "", "outHeight", "updateDiskCacheKey", "", "messageDigest", "Ljava/security/MessageDigest;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CenterOverflowed extends FitCenter {
    private static final String GlideCacheKey = "com.cccis.cccone.app.imaging.CenterOverflowed";
    private static final byte[] GlideCacheKeyBytes;
    public static final int $stable = 8;

    @Override // com.bumptech.glide.load.resource.bitmap.FitCenter, com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(BitmapPool pool, Bitmap toTransform, int outWidth, int outHeight) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(toTransform, "toTransform");
        if (toTransform.getWidth() != outWidth || toTransform.getHeight() != outHeight) {
            float fMax = Math.max(outWidth / toTransform.getWidth(), outHeight / toTransform.getHeight());
            int iRoundToInt = MathKt.roundToInt(toTransform.getWidth() * fMax);
            int iRoundToInt2 = MathKt.roundToInt(toTransform.getHeight() * fMax);
            if (toTransform.getWidth() != iRoundToInt || toTransform.getHeight() != iRoundToInt2) {
                Bitmap bitmap = pool.get((int) (toTransform.getWidth() * fMax), (int) (toTransform.getHeight() * fMax), GlideUtilKt.getNonNullConfig(toTransform));
                Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
                TransformationUtils.setAlpha(toTransform, bitmap);
                Matrix matrix = new Matrix();
                matrix.setScale(fMax, fMax);
                GlideUtilKt.applyMatrix(toTransform, bitmap, matrix);
                return bitmap;
            }
        }
        return toTransform;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.FitCenter, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
        messageDigest.update(GlideCacheKeyBytes);
    }

    static {
        Charset CHARSET = Key.CHARSET;
        Intrinsics.checkNotNullExpressionValue(CHARSET, "CHARSET");
        byte[] bytes = GlideCacheKey.getBytes(CHARSET);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        GlideCacheKeyBytes = bytes;
    }
}
