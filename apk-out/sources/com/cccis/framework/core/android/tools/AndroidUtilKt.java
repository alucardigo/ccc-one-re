package com.cccis.framework.core.android.tools;

import android.app.Activity;
import android.view.Window;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidUtilKt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\"\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\"\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0014\u0010\u0011\u001a\u00020\u0005*\u00020\u00072\b\b\u0001\u0010\u0012\u001a\u00020\u000bJ\u0012\u0010\u0013\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t¨\u0006\u0015"}, d2 = {"Lcom/cccis/framework/core/android/tools/AndroidUtilKt;", "", "<init>", "()V", "configureStatusBarWithResources", "", "activity", "Landroid/app/Activity;", "isDarkTheme", "", "statusBarColor", "", "configureStatusBarWithColor", "configureStatusBar", "window", "Landroid/view/Window;", "getSysytemUiVisibilityFlags", "setStatusBarColor", TypedValues.Custom.S_COLOR, "setSystemBarTheme", "isDark", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidUtilKt {
    public static final AndroidUtilKt INSTANCE = new AndroidUtilKt();

    private AndroidUtilKt() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Not reliable for changing same activity theme over and over again", replaceWith = @ReplaceWith(expression = "Activity.setSystemBarTheme(isDark)", imports = {"com.cccis.core.android.tools.AndroidUtilKt.setSystemBarTheme"}))
    public final void configureStatusBarWithResources(Activity activity, boolean isDarkTheme, int statusBarColor) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            configureStatusBar(window, isDarkTheme, ContextCompat.getColor(activity, statusBarColor));
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Not reliable for changing same activity theme over and over again", replaceWith = @ReplaceWith(expression = "Activity.setSystemBarTheme(isDark)", imports = {"com.cccis.core.android.tools.AndroidUtilKt.setSystemBarTheme"}))
    public final void configureStatusBarWithColor(Activity activity, boolean isDarkTheme, int statusBarColor) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        configureStatusBar(window, isDarkTheme, statusBarColor);
    }

    private final void configureStatusBar(Window window, boolean isDarkTheme, int statusBarColor) {
        window.setStatusBarColor(statusBarColor);
        window.getDecorView().setSystemUiVisibility(getSysytemUiVisibilityFlags(window, isDarkTheme));
    }

    private final int getSysytemUiVisibilityFlags(Window window, boolean isDarkTheme) {
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        return !isDarkTheme ? systemUiVisibility | 8192 : systemUiVisibility ^ 8192;
    }

    public final void setStatusBarColor(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.getWindow().setStatusBarColor(i);
    }

    public final void setSystemBarTheme(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        AndroidUtil.setSystemBarTheme(activity, z);
    }
}
