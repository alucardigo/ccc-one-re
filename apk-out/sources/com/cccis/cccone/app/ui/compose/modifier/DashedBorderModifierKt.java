package com.cccis.cccone.app.ui.compose.modifier;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DashedBorderModifier.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"dashedBorder", "Landroidx/compose/ui/Modifier;", "strokeWidth", "Landroidx/compose/ui/unit/Dp;", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "cornerRadiusDp", "dashedBorder-aa2Vgzc", "(Landroidx/compose/ui/Modifier;FJF)Landroidx/compose/ui/Modifier;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DashedBorderModifierKt {
    /* JADX INFO: renamed from: dashedBorder-aa2Vgzc, reason: not valid java name */
    public static final Modifier m10784dashedBorderaa2Vgzc(Modifier dashedBorder, final float f, final long j, final float f2) {
        Intrinsics.checkNotNullParameter(dashedBorder, "$this$dashedBorder");
        return ComposedModifierKt.composed$default(dashedBorder, null, new Function3() { // from class: com.cccis.cccone.app.ui.compose.modifier.DashedBorderModifierKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return DashedBorderModifierKt.dashedBorder_aa2Vgzc$lambda$0(j, f, f2, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    static final Modifier dashedBorder_aa2Vgzc$lambda$0(final long j, float f, float f2, Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1479804259);
        ComposerKt.sourceInformation(composer, "C16@627L7,21@820L470:DashedBorderModifier.kt#e9m3nn");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1479804259, i, -1, "com.cccis.cccone.app.ui.compose.modifier.dashedBorder.<anonymous> (DashedBorderModifier.kt:16)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Density density = (Density) objConsume;
        final float fMo1631toPx0680j_4 = density.mo1631toPx0680j_4(f);
        final float fMo1631toPx0680j_5 = density.mo1631toPx0680j_4(f2);
        Modifier.Companion companion = Modifier.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 457725753, "CC(remember):DashedBorderModifier.kt#9igjgp");
        boolean zChanged = composer.changed(fMo1631toPx0680j_4) | composer.changed(fMo1631toPx0680j_5) | composer.changed(j);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.modifier.DashedBorderModifierKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DashedBorderModifierKt.dashedBorder_aa2Vgzc$lambda$0$2$0(fMo1631toPx0680j_4, fMo1631toPx0680j_5, j, (CacheDrawScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierThen = composed.then(DrawModifierKt.drawWithCache(companion, (Function1) objRememberedValue));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierThen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DrawResult dashedBorder_aa2Vgzc$lambda$0$2$0(final float f, final float f2, final long j, CacheDrawScope drawWithCache) {
        Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
        return drawWithCache.onDrawBehind(new Function1() { // from class: com.cccis.cccone.app.ui.compose.modifier.DashedBorderModifierKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DashedBorderModifierKt.dashedBorder_aa2Vgzc$lambda$0$2$0$0(f, f2, j, (DrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dashedBorder_aa2Vgzc$lambda$0$2$0$0(float f, float f2, long j, DrawScope onDrawBehind) {
        Intrinsics.checkNotNullParameter(onDrawBehind, "$this$onDrawBehind");
        DrawScope.m7157drawRoundRectuAw5IA$default(onDrawBehind, j, 0L, 0L, CornerRadius.m6279constructorimpl((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)), new Stroke(f, 0.0f, 0, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{10.0f, 10.0f}, 0.0f), 14, null), 0.0f, null, 0, 230, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: dashedBorder-aa2Vgzc$default, reason: not valid java name */
    public static /* synthetic */ Modifier m10785dashedBorderaa2Vgzc$default(Modifier modifier, float f, long j, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = Dp.m9424constructorimpl(0.0f);
        }
        return m10784dashedBorderaa2Vgzc(modifier, f, j, f2);
    }
}
