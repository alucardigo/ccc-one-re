package com.google.accompanist.insets;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\u0005\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"navigationBarsHeight", "Landroidx/compose/ui/Modifier;", "additional", "Landroidx/compose/ui/unit/Dp;", "navigationBarsHeight-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "navigationBarsWidth", "side", "Lcom/google/accompanist/insets/HorizontalSide;", "navigationBarsWidth-wH6b6FI", "(Landroidx/compose/ui/Modifier;Lcom/google/accompanist/insets/HorizontalSide;F)Landroidx/compose/ui/Modifier;", "statusBarsHeight", "statusBarsHeight-3ABfNKs", "insets_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SizeKt {
    /* JADX INFO: renamed from: statusBarsHeight-3ABfNKs, reason: not valid java name */
    public static final Modifier m11577statusBarsHeight3ABfNKs(Modifier statusBarsHeight, final float f) {
        Intrinsics.checkNotNullParameter(statusBarsHeight, "$this$statusBarsHeight");
        return ComposedModifierKt.composed$default(statusBarsHeight, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.google.accompanist.insets.SizeKt$statusBarsHeight$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(328815034);
                ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localWindowInsets);
                ComposerKt.sourceInformationMarkerEnd(composer);
                InsetsSizeModifier insetsSizeModifier = new InsetsSizeModifier(((WindowInsets) objConsume).getStatusBars(), null, 0.0f, VerticalSide.Top, f, 6, null);
                composer.endReplaceableGroup();
                return insetsSizeModifier;
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: navigationBarsHeight-3ABfNKs, reason: not valid java name */
    public static final Modifier m11573navigationBarsHeight3ABfNKs(Modifier navigationBarsHeight, final float f) {
        Intrinsics.checkNotNullParameter(navigationBarsHeight, "$this$navigationBarsHeight");
        return ComposedModifierKt.composed$default(navigationBarsHeight, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.google.accompanist.insets.SizeKt$navigationBarsHeight$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(2045357157);
                ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localWindowInsets);
                ComposerKt.sourceInformationMarkerEnd(composer);
                InsetsSizeModifier insetsSizeModifier = new InsetsSizeModifier(((WindowInsets) objConsume).getNavigationBars(), null, 0.0f, VerticalSide.Bottom, f, 6, null);
                composer.endReplaceableGroup();
                return insetsSizeModifier;
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: navigationBarsWidth-wH6b6FI, reason: not valid java name */
    public static final Modifier m11575navigationBarsWidthwH6b6FI(Modifier navigationBarsWidth, final HorizontalSide side, final float f) {
        Intrinsics.checkNotNullParameter(navigationBarsWidth, "$this$navigationBarsWidth");
        Intrinsics.checkNotNullParameter(side, "side");
        return ComposedModifierKt.composed$default(navigationBarsWidth, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.google.accompanist.insets.SizeKt$navigationBarsWidth$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(1497351477);
                ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localWindowInsets);
                ComposerKt.sourceInformationMarkerEnd(composer);
                InsetsSizeModifier insetsSizeModifier = new InsetsSizeModifier(((WindowInsets) objConsume).getNavigationBars(), side, f, null, 0.0f, 24, null);
                composer.endReplaceableGroup();
                return insetsSizeModifier;
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: statusBarsHeight-3ABfNKs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m11578statusBarsHeight3ABfNKs$default(Modifier modifier, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m9424constructorimpl(0.0f);
        }
        return m11577statusBarsHeight3ABfNKs(modifier, f);
    }

    /* JADX INFO: renamed from: navigationBarsHeight-3ABfNKs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m11574navigationBarsHeight3ABfNKs$default(Modifier modifier, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m9424constructorimpl(0.0f);
        }
        return m11573navigationBarsHeight3ABfNKs(modifier, f);
    }

    /* JADX INFO: renamed from: navigationBarsWidth-wH6b6FI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m11576navigationBarsWidthwH6b6FI$default(Modifier modifier, HorizontalSide horizontalSide, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = Dp.m9424constructorimpl(0.0f);
        }
        return m11575navigationBarsWidthwH6b6FI(modifier, horizontalSide, f);
    }
}
