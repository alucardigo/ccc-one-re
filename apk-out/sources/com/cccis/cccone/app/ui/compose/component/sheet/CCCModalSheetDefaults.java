package com.cccis.cccone.app.ui.compose.component.sheet;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0016\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/sheet/CCCModalSheetDefaults;", "", "<init>", "()V", "Shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "ScrimColor", "Landroidx/compose/ui/graphics/Color;", "getScrimColor-0d7_KjU", "()J", "J", "EnterSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "getEnterSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "ExitSpec", "getExitSpec", "SettleSpec", "getSettleSpec", "DismissFraction", "DismissVelocity", "ContentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getContentWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCModalSheetDefaults {
    public static final float DismissFraction = 0.5f;
    public static final float DismissVelocity = 1500.0f;
    public static final CCCModalSheetDefaults INSTANCE = new CCCModalSheetDefaults();
    private static final Shape Shape = RoundedCornerShapeKt.m2354RoundedCornerShapea9UjIt4$default(Dp.m9424constructorimpl(28.0f), Dp.m9424constructorimpl(28.0f), 0.0f, 0.0f, 12, null);
    private static final long ScrimColor = Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
    private static final AnimationSpec<Float> EnterSpec = AnimationSpecKt.tween$default(250, 0, null, 6, null);
    private static final AnimationSpec<Float> ExitSpec = AnimationSpecKt.tween$default(200, 0, null, 6, null);
    private static final AnimationSpec<Float> SettleSpec = AnimationSpecKt.spring$default(1.0f, 700.0f, null, 4, null);
    public static final int $stable = 8;

    private CCCModalSheetDefaults() {
    }

    public final Shape getShape() {
        return Shape;
    }

    /* JADX INFO: renamed from: getScrimColor-0d7_KjU, reason: not valid java name */
    public final long m10772getScrimColor0d7_KjU() {
        return ScrimColor;
    }

    public final AnimationSpec<Float> getEnterSpec() {
        return EnterSpec;
    }

    public final AnimationSpec<Float> getExitSpec() {
        return ExitSpec;
    }

    public final AnimationSpec<Float> getSettleSpec() {
        return SettleSpec;
    }

    public final WindowInsets getContentWindowInsets(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1723430525, "C(<get-ContentWindowInsets>)101@4710L11:CCCModalSheet.kt#24juri");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1723430525, i, -1, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults.<get-ContentWindowInsets> (CCCModalSheet.kt:101)");
        }
        WindowInsets windowInsetsM2117onlybOOhFvg = WindowInsetsKt.m2117onlybOOhFvg(WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6), WindowInsetsSides.INSTANCE.m2137getBottomJoeWqyM());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return windowInsetsM2117onlybOOhFvg;
    }
}
