package com.cccis.framework.core.android.base;

import android.app.Activity;
import com.cccis.framework.core.android.objectModel.ScreenBrightness;
import com.cccis.framework.core.android.tools.ScreenUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Activity+Util.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002¨\u0006\b"}, d2 = {"brightenScreen", "", "Landroid/app/Activity;", "brightness", "", "(Landroid/app/Activity;Ljava/lang/Float;)V", "dimScreen", "resetScreenBrightness", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Activity_UtilKt {
    public static /* synthetic */ void brightenScreen$default(Activity activity, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = null;
        }
        brightenScreen(activity, f);
    }

    public static final void brightenScreen(Activity activity, Float f) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        ScreenUtil.setScreenBrightness(activity, f == null ? ScreenBrightness.HIGH.INSTANCE : new ScreenBrightness.CUSTOM(f.floatValue()));
    }

    public static final void dimScreen(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        ScreenUtil.setScreenBrightness(activity, ScreenBrightness.LOW.INSTANCE);
    }

    public static final void resetScreenBrightness(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        ScreenUtil.setScreenBrightness(activity, ScreenBrightness.SYSTEM.INSTANCE);
    }
}
