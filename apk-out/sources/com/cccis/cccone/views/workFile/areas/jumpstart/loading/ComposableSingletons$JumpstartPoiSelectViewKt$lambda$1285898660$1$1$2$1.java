package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartPoiSelectView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1 implements Function1<DrawScope, Unit> {
    public static final ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1 INSTANCE = new ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1();

    ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1() {
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
        invoke2(drawScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float f = drawBehind.mo1631toPx0680j_4(Dp.m9424constructorimpl(1.0f));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.mo7161getSizeNHjbRc() & 4294967295L));
        DrawScope.m7147drawLineNGM6Ib0$default(drawBehind, ColorKt.Color(1627389952), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo7161getSizeNHjbRc() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat)))), f, 0, null, 0.0f, null, 0, 496, null);
    }
}
