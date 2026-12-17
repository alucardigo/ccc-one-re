package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowSizeClassHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/DpWidthSizeClasses;", "", "<init>", "()V", "Compact", "Landroidx/compose/ui/unit/Dp;", "getCompact-D9Ej5fM", "()F", "F", "Medium", "getMedium-D9Ej5fM", "Expanded", "getExpanded-D9Ej5fM", "Large", "getLarge-D9Ej5fM", "ExtraLarge", "getExtraLarge-D9Ej5fM", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DpWidthSizeClasses {
    public static final int $stable = 0;
    public static final DpWidthSizeClasses INSTANCE = new DpWidthSizeClasses();
    private static final float Compact = Dp.m9424constructorimpl(0.0f);
    private static final float Medium = Dp.m9424constructorimpl(600.0f);
    private static final float Expanded = Dp.m9424constructorimpl(840.0f);
    private static final float Large = Dp.m9424constructorimpl(1200.0f);
    private static final float ExtraLarge = Dp.m9424constructorimpl(1600.0f);

    private DpWidthSizeClasses() {
    }

    /* JADX INFO: renamed from: getCompact-D9Ej5fM, reason: not valid java name */
    public final float m4550getCompactD9Ej5fM() {
        return Compact;
    }

    /* JADX INFO: renamed from: getMedium-D9Ej5fM, reason: not valid java name */
    public final float m4554getMediumD9Ej5fM() {
        return Medium;
    }

    /* JADX INFO: renamed from: getExpanded-D9Ej5fM, reason: not valid java name */
    public final float m4551getExpandedD9Ej5fM() {
        return Expanded;
    }

    /* JADX INFO: renamed from: getLarge-D9Ej5fM, reason: not valid java name */
    public final float m4553getLargeD9Ej5fM() {
        return Large;
    }

    /* JADX INFO: renamed from: getExtraLarge-D9Ej5fM, reason: not valid java name */
    public final float m4552getExtraLargeD9Ej5fM() {
        return ExtraLarge;
    }
}
