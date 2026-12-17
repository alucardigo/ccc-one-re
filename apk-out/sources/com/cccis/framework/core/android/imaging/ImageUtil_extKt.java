package com.cccis.framework.core.android.imaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ImageUtil+ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"decodeSampledBitmap", "Landroid/graphics/Bitmap;", "Lcom/cccis/framework/core/android/imaging/ImageUtil;", "bytes", "", "reqWidth", "", "reqHeight", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImageUtil_extKt {
    public static final Bitmap decodeSampledBitmap(ImageUtil imageUtil, byte[] bytes, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageUtil, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = RangesKt.coerceAtLeast(ImageUtil.calculateInSampleSize(options.outWidth, options.outHeight, i, i2), 1);
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options2.inDither = false;
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options2);
    }
}
