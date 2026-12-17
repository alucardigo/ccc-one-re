package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/BottomSheetScaffoldDefaults;", "", "<init>", "()V", "FirstSheetElevation", "Landroidx/compose/ui/unit/Dp;", "getFirstSheetElevation-D9Ej5fM", "()F", "F", "SecondSheetElevation", "getSecondSheetElevation-D9Ej5fM", "FirstSheetPeekHeight", "getFirstSheetPeekHeight-D9Ej5fM", "SecondSheetPeekHeight", "getSecondSheetPeekHeight-D9Ej5fM", "defaultTopPadding", "getDefaultTopPadding-D9Ej5fM", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetScaffoldDefaults {
    public static final int $stable = 0;
    public static final BottomSheetScaffoldDefaults INSTANCE = new BottomSheetScaffoldDefaults();
    private static final float FirstSheetElevation = Dp.m9424constructorimpl(12.0f);
    private static final float SecondSheetElevation = Dp.m9424constructorimpl(24.0f);
    private static final float FirstSheetPeekHeight = Dp.m9424constructorimpl(60.0f);
    private static final float SecondSheetPeekHeight = Dp.m9424constructorimpl(0.0f);
    private static final float defaultTopPadding = Dp.m9424constructorimpl(10.0f);

    private BottomSheetScaffoldDefaults() {
    }

    /* JADX INFO: renamed from: getFirstSheetElevation-D9Ej5fM, reason: not valid java name */
    public final float m10644getFirstSheetElevationD9Ej5fM() {
        return FirstSheetElevation;
    }

    /* JADX INFO: renamed from: getSecondSheetElevation-D9Ej5fM, reason: not valid java name */
    public final float m10646getSecondSheetElevationD9Ej5fM() {
        return SecondSheetElevation;
    }

    /* JADX INFO: renamed from: getFirstSheetPeekHeight-D9Ej5fM, reason: not valid java name */
    public final float m10645getFirstSheetPeekHeightD9Ej5fM() {
        return FirstSheetPeekHeight;
    }

    /* JADX INFO: renamed from: getSecondSheetPeekHeight-D9Ej5fM, reason: not valid java name */
    public final float m10647getSecondSheetPeekHeightD9Ej5fM() {
        return SecondSheetPeekHeight;
    }

    /* JADX INFO: renamed from: getDefaultTopPadding-D9Ej5fM, reason: not valid java name */
    public final float m10643getDefaultTopPaddingD9Ej5fM() {
        return defaultTopPadding;
    }
}
