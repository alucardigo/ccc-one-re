package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.ui.unit.Dp;
import androidx.window.core.layout.WindowSizeClass;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowSizeClassHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0018\u0010\u000e\u001a\u00020\n*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"WidthSizeClasses", "Landroidx/compose/material3/adaptive/navigationsuite/DpWidthSizeClasses;", "Landroidx/window/core/layout/WindowSizeClass$Companion;", "getWidthSizeClasses", "(Landroidx/window/core/layout/WindowSizeClass$Companion;)Landroidx/compose/material3/adaptive/navigationsuite/DpWidthSizeClasses;", "HeightSizeClasses", "Landroidx/compose/material3/adaptive/navigationsuite/DpHeightSizeClasses;", "getHeightSizeClasses", "(Landroidx/window/core/layout/WindowSizeClass$Companion;)Landroidx/compose/material3/adaptive/navigationsuite/DpHeightSizeClasses;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "Landroidx/window/core/layout/WindowSizeClass;", "getMinWidth", "(Landroidx/window/core/layout/WindowSizeClass;)F", "minHeight", "getMinHeight", "material3-adaptive-navigation-suite"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WindowSizeClassHelperKt {
    public static final DpWidthSizeClasses getWidthSizeClasses(WindowSizeClass.Companion companion) {
        return DpWidthSizeClasses.INSTANCE;
    }

    public static final DpHeightSizeClasses getHeightSizeClasses(WindowSizeClass.Companion companion) {
        return DpHeightSizeClasses.INSTANCE;
    }

    public static final float getMinWidth(WindowSizeClass windowSizeClass) {
        return Dp.m9424constructorimpl(windowSizeClass.getMinWidthDp());
    }

    public static final float getMinHeight(WindowSizeClass windowSizeClass) {
        return Dp.m9424constructorimpl(windowSizeClass.getMinHeightDp());
    }
}
