package com.cccis.cccone.app.ui.compose.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomShadowModifier.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a;\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"bottomShadow", "Landroidx/compose/ui/Modifier;", "shadowColor", "Landroidx/compose/ui/graphics/Color;", "shadowHeight", "Landroidx/compose/ui/unit/Dp;", "shadowAlpha", "", "yOffset", "bottomShadow-17HBZg0", "(Landroidx/compose/ui/Modifier;JFFF)Landroidx/compose/ui/Modifier;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BottomShadowModifierKt {
    /* JADX INFO: renamed from: bottomShadow-17HBZg0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m10782bottomShadow17HBZg0$default(Modifier modifier, long j, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Color.INSTANCE.m6613getBlack0d7_KjU();
        }
        long j2 = j;
        if ((i & 2) != 0) {
            f = Dp.m9424constructorimpl(8.0f);
        }
        float f4 = f;
        if ((i & 4) != 0) {
            f2 = 0.25f;
        }
        float f5 = f2;
        if ((i & 8) != 0) {
            f3 = Dp.m9424constructorimpl(0.0f);
        }
        return m10781bottomShadow17HBZg0(modifier, j2, f4, f5, f3);
    }

    /* JADX INFO: renamed from: bottomShadow-17HBZg0, reason: not valid java name */
    public static final Modifier m10781bottomShadow17HBZg0(Modifier bottomShadow, final long j, final float f, final float f2, final float f3) {
        Intrinsics.checkNotNullParameter(bottomShadow, "$this$bottomShadow");
        return bottomShadow.then(DrawModifierKt.drawWithCache(bottomShadow, new Function1() { // from class: com.cccis.cccone.app.ui.compose.modifier.BottomShadowModifierKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomShadowModifierKt.bottomShadow_17HBZg0$lambda$0(f, f3, j, f2, (CacheDrawScope) obj);
            }
        }));
    }

    static final DrawResult bottomShadow_17HBZg0$lambda$0(float f, float f2, long j, float f3, CacheDrawScope drawWithCache) {
        Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
        final float f4 = drawWithCache.mo1631toPx0680j_4(f);
        float f5 = drawWithCache.mo1631toPx0680j_4(f2);
        final float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawWithCache.m6105getSizeNHjbRc() & 4294967295L)) - f4) - f5;
        final Brush brushM6542verticalGradient8A3gB4$default = Brush.Companion.m6542verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m6577boximpl(Color.m6586copywmQWz5c$default(j, f3, 0.0f, 0.0f, 0.0f, 14, null)), Color.m6577boximpl(Color.INSTANCE.m6622getTransparent0d7_KjU())}), fIntBitsToFloat, Float.intBitsToFloat((int) (drawWithCache.m6105getSizeNHjbRc() & 4294967295L)) - f5, 0, 8, (Object) null);
        return drawWithCache.onDrawWithContent(new Function1() { // from class: com.cccis.cccone.app.ui.compose.modifier.BottomShadowModifierKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomShadowModifierKt.bottomShadow_17HBZg0$lambda$0$0(brushM6542verticalGradient8A3gB4$default, fIntBitsToFloat, f4, (ContentDrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bottomShadow_17HBZg0$lambda$0$0(Brush brush, float f, float f2, ContentDrawScope onDrawWithContent) {
        Intrinsics.checkNotNullParameter(onDrawWithContent, "$this$onDrawWithContent");
        onDrawWithContent.drawContent();
        DrawScope.m7154drawRectAsUm42w$default(onDrawWithContent, brush, Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)), Size.m6385constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (onDrawWithContent.mo7161getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }
}
