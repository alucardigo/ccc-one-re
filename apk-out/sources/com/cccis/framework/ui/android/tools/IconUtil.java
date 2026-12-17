package com.cccis.framework.ui.android.tools;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/framework/ui/android/tools/IconUtil;", "", "<init>", "()V", "TOOLBAR_CLOSE_ICON_DP", "", "getCloseIcon", "Landroid/graphics/drawable/BitmapDrawable;", "context", "Landroid/content/Context;", "res", "Landroid/content/res/Resources;", "dpSize", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IconUtil {
    public static final IconUtil INSTANCE = new IconUtil();
    public static final int TOOLBAR_CLOSE_ICON_DP = 16;

    private IconUtil() {
    }

    @JvmStatic
    public static final BitmapDrawable getCloseIcon(Context context, Resources res, int dpSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(res, "res");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(res, R.drawable.x_mask_16x16);
        int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(context, dpSize);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, iConvertDipToPixel, iConvertDipToPixel, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return new BitmapDrawable(res, bitmapCreateScaledBitmap);
    }
}
