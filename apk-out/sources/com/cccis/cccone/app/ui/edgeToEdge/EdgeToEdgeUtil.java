package com.cccis.cccone.app.ui.edgeToEdge;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeToEdgeUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\"\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ \u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/ui/edgeToEdge/EdgeToEdgeUtil;", "", "<init>", "()V", "configureComposeSystemBarColorAndPadding", "", "activity", "Landroid/app/Activity;", "systemBarColor", "", "isDark", "", "navBarHeightPx", "(Landroid/app/Activity;IZLjava/lang/Integer;)V", "getStatusBarHeightPx", "insets", "Landroid/view/WindowInsets;", "getNavbarHeightPx", "configureSystemBarsColor", "colorResourceId", "setInternalStatusBarColor", "resolvedColor", "paintDecorBars", "applyEdgeToEdgeFix", "rootView", "Landroid/view/View;", "updateSystemMarginUsingInsets", Promotion.ACTION_VIEW, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EdgeToEdgeUtil {
    public static final int $stable = 0;
    public static final EdgeToEdgeUtil INSTANCE = new EdgeToEdgeUtil();

    private EdgeToEdgeUtil() {
    }

    public static /* synthetic */ void configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil edgeToEdgeUtil, Activity activity, int i, boolean z, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        edgeToEdgeUtil.configureComposeSystemBarColorAndPadding(activity, i, z, num);
    }

    public final void configureComposeSystemBarColorAndPadding(final Activity activity, int systemBarColor, final boolean isDark, final Integer navBarHeightPx) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final int orResolve = ColorResCache.INSTANCE.getOrResolve(activity, systemBarColor);
        if (Build.VERSION.SDK_INT >= 30) {
            activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil$$ExternalSyntheticLambda8
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$lambda$0(navBarHeightPx, orResolve, activity, isDark, view, windowInsets);
                }
            });
        } else {
            AndroidUtilKt.INSTANCE.setStatusBarColor(activity, orResolve);
            AndroidUtilKt.INSTANCE.setSystemBarTheme(activity, isDark);
        }
    }

    static final WindowInsets configureComposeSystemBarColorAndPadding$lambda$0(Integer num, int i, Activity activity, boolean z, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        EdgeToEdgeUtil edgeToEdgeUtil = INSTANCE;
        view.setPadding(0, edgeToEdgeUtil.getStatusBarHeightPx(insets), 0, num != null ? num.intValue() : edgeToEdgeUtil.getNavbarHeightPx(insets));
        view.setBackgroundColor(i);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        if (!z) {
            insetsController.setAppearanceLightStatusBars(true);
            insetsController.setAppearanceLightNavigationBars(true);
        } else {
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
        }
        return WindowInsets.CONSUMED;
    }

    private final int getStatusBarHeightPx(WindowInsets insets) {
        if (Build.VERSION.SDK_INT >= 35) {
            return insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars()).top;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            return insets2.top;
        }
        return insets.getStableInsetTop();
    }

    private final int getNavbarHeightPx(WindowInsets insets) {
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            return insetsIgnoringVisibility.bottom;
        }
        return insets.getStableInsetBottom();
    }

    public static /* synthetic */ void configureSystemBarsColor$default(EdgeToEdgeUtil edgeToEdgeUtil, Activity activity, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        edgeToEdgeUtil.configureSystemBarsColor(activity, i, z);
    }

    public final void configureSystemBarsColor(Activity activity, int colorResourceId, boolean isDark) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        setInternalStatusBarColor(activity, ColorResCache.INSTANCE.getOrResolve(activity, colorResourceId), isDark);
    }

    private final void setInternalStatusBarColor(final Activity activity, final int resolvedColor, final boolean isDark) {
        if (Build.VERSION.SDK_INT >= 35) {
            paintDecorBars(activity, resolvedColor, isDark);
            activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil$$ExternalSyntheticLambda9
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return EdgeToEdgeUtil.setInternalStatusBarColor$lambda$0(activity, resolvedColor, isDark, view, windowInsets);
                }
            });
        } else {
            AndroidUtilKt.INSTANCE.setStatusBarColor(activity, resolvedColor);
            AndroidUtilKt.INSTANCE.setSystemBarTheme(activity, isDark);
        }
    }

    static final WindowInsets setInternalStatusBarColor$lambda$0(Activity activity, int i, boolean z, View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsets, "<unused var>");
        INSTANCE.paintDecorBars(activity, i, z);
        return WindowInsets.CONSUMED;
    }

    private final void paintDecorBars(Activity activity, int resolvedColor, boolean isDark) {
        activity.getWindow().getDecorView().setBackgroundColor(resolvedColor);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        if (!isDark) {
            insetsController.setAppearanceLightStatusBars(true);
            insetsController.setAppearanceLightNavigationBars(true);
        } else {
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
        }
    }

    public final void applyEdgeToEdgeFix(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (rootView.isAttachedToWindow()) {
            updateSystemMarginUsingInsets(rootView, rootView.getRootWindowInsets());
        } else {
            rootView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil.applyEdgeToEdgeFix.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    EdgeToEdgeUtil.INSTANCE.updateSystemMarginUsingInsets(v, v.getRootWindowInsets());
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    v.removeOnAttachStateChangeListener(this);
                }
            });
        }
    }

    public final void updateSystemMarginUsingInsets(View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT < 35 || insets == null) {
            return;
        }
        Insets insets2 = insets.getInsets(WindowInsets.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        int i = insetsIgnoringVisibility.top;
        int i2 = insets2.bottom > 0 ? insets2.bottom : insetsIgnoringVisibility.bottom;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.topMargin == i && marginLayoutParams.bottomMargin == i2) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = marginLayoutParams2;
        marginLayoutParams3.topMargin = i;
        marginLayoutParams3.bottomMargin = i2;
        view.setLayoutParams(marginLayoutParams2);
    }
}
