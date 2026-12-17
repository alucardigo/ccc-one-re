package com.google.accompanist.insets;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.window.core.layout.WindowSizeClass;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001am\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005H\u0086\b\u001a\r\u0010\u0016\u001a\u00020\u0011*\u00020\u0011H\u0086\b\u001a+\u0010\u0017\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0086\b\u001a\r\u0010\u0018\u001a\u00020\u0011*\u00020\u0011H\u0086\b\u001a\r\u0010\u0019\u001a\u00020\u0011*\u00020\u0011H\u0086\b\u001a\u0017\u0010\u001a\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u0005H\u0086\b\u001a5\u0010\u001a\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005H\u0086\b\u001aV\u0010\u001c\u001a\u00020\u0001*\u00020\u001d2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\nH\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010!\u001aj\u0010\u001c\u001a\u00020\u0001*\u00020\u001d2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nH\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"rememberInsetsPaddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "insets", "Lcom/google/accompanist/insets/Insets;", "applyStart", "", "applyTop", "applyEnd", "applyBottom", "additionalStart", "Landroidx/compose/ui/unit/Dp;", "additionalTop", "additionalEnd", "additionalBottom", "rememberInsetsPaddingValues-s2pLCVw", "(Lcom/google/accompanist/insets/Insets;ZZZZFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/layout/PaddingValues;", "cutoutPadding", "Landroidx/compose/ui/Modifier;", "start", "top", "end", "bottom", "imePadding", "navigationBarsPadding", "navigationBarsWithImePadding", "statusBarsPadding", "systemBarsPadding", "enabled", "toPaddingValues", "Lcom/google/accompanist/insets/WindowInsets$Type;", "additionalHorizontal", "additionalVertical", "toPaddingValues-nbWgWpA", "(Lcom/google/accompanist/insets/WindowInsets$Type;ZZZZFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/layout/PaddingValues;", "toPaddingValues-s2pLCVw", "(Lcom/google/accompanist/insets/WindowInsets$Type;ZZZZFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/layout/PaddingValues;", "insets_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PaddingKt {

    /* JADX INFO: renamed from: com.google.accompanist.insets.PaddingKt$systemBarsPadding$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class C12781 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12781(boolean z) {
            super(3);
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            composer.startReplaceableGroup(492845840);
            ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
            ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localWindowInsets);
            ComposerKt.sourceInformationMarkerEnd(composer);
            WindowInsets.Type systemBars = ((WindowInsets) objConsume).getSystemBars();
            boolean z = this.$enabled;
            Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(systemBars, z, z, z, z, 0.0f, 0.0f, 0.0f, 0.0f, composer, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND));
            composer.endReplaceableGroup();
            return modifierPadding;
        }
    }

    public static final Modifier systemBarsPadding(Modifier modifier, boolean z) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new C12781(z), 1, null);
    }

    public static /* synthetic */ Modifier systemBarsPadding$default(Modifier modifier, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new C12781(z), 1, null);
    }

    public static /* synthetic */ Modifier systemBarsPadding$default(Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new AnonymousClass2(z, z2, z3, z4), 1, null);
    }

    /* JADX INFO: renamed from: com.google.accompanist.insets.PaddingKt$systemBarsPadding$2, reason: invalid class name */
    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ boolean $bottom;
        final /* synthetic */ boolean $end;
        final /* synthetic */ boolean $start;
        final /* synthetic */ boolean $top;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, boolean z2, boolean z3, boolean z4) {
            super(3);
            this.$start = z;
            this.$top = z2;
            this.$end = z3;
            this.$bottom = z4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            composer.startReplaceableGroup(492847071);
            ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
            ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localWindowInsets);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume).getSystemBars(), this.$start, this.$top, this.$end, this.$bottom, 0.0f, 0.0f, 0.0f, 0.0f, composer, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND));
            composer.endReplaceableGroup();
            return modifierPadding;
        }
    }

    public static final Modifier systemBarsPadding(Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new AnonymousClass2(z, z2, z3, z4), 1, null);
    }

    public static final Modifier statusBarsPadding(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.google.accompanist.insets.PaddingKt.statusBarsPadding.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return invoke(modifier2, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(-1764407723);
                ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localWindowInsets);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume).getStatusBars(), false, true, false, false, 0.0f, 0.0f, 0.0f, 0.0f, composer, 384, TypedValues.PositionType.TYPE_PERCENT_X));
                composer.endReplaceableGroup();
                return modifierPadding;
            }
        }, 1, null);
    }

    public static /* synthetic */ Modifier navigationBarsPadding$default(Modifier modifier, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new C12751(z2, z3, z), 1, null);
    }

    /* JADX INFO: renamed from: com.google.accompanist.insets.PaddingKt$navigationBarsPadding$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class C12751 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ boolean $bottom;
        final /* synthetic */ boolean $end;
        final /* synthetic */ boolean $start;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12751(boolean z, boolean z2, boolean z3) {
            super(3);
            this.$start = z;
            this.$end = z2;
            this.$bottom = z3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            composer.startReplaceableGroup(-91240551);
            ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
            ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localWindowInsets);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume).getNavigationBars(), this.$start, false, this.$end, this.$bottom, 0.0f, 0.0f, 0.0f, 0.0f, composer, 0, 484));
            composer.endReplaceableGroup();
            return modifierPadding;
        }
    }

    public static final Modifier navigationBarsPadding(Modifier modifier, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new C12751(z2, z3, z), 1, null);
    }

    public static final Modifier imePadding(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.google.accompanist.insets.PaddingKt.imePadding.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return invoke(modifier2, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(637062173);
                ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localWindowInsets);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume).getIme(), true, false, true, true, 0.0f, 0.0f, 0.0f, 0.0f, composer, 27696, 484));
                composer.endReplaceableGroup();
                return modifierPadding;
            }
        }, 1, null);
    }

    public static /* synthetic */ Modifier cutoutPadding$default(Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new AnonymousClass1(z, z2, z3, z4), 1, null);
    }

    /* JADX INFO: renamed from: com.google.accompanist.insets.PaddingKt$cutoutPadding$1, reason: invalid class name */
    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ boolean $bottom;
        final /* synthetic */ boolean $end;
        final /* synthetic */ boolean $start;
        final /* synthetic */ boolean $top;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, boolean z2, boolean z3, boolean z4) {
            super(3);
            this.$start = z;
            this.$top = z2;
            this.$end = z3;
            this.$bottom = z4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            composer.startReplaceableGroup(-246025298);
            ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
            ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localWindowInsets);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume).getDisplayCutout(), this.$start, this.$top, this.$end, this.$bottom, 0.0f, 0.0f, 0.0f, 0.0f, composer, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND));
            composer.endReplaceableGroup();
            return modifierPadding;
        }
    }

    public static final Modifier cutoutPadding(Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new AnonymousClass1(z, z2, z3, z4), 1, null);
    }

    public static final Modifier navigationBarsWithImePadding(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.google.accompanist.insets.PaddingKt.navigationBarsWithImePadding.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return invoke(modifier2, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(-1141332164);
                ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localWindowInsets);
                ComposerKt.sourceInformationMarkerEnd(composer);
                WindowInsets.Type ime = ((WindowInsets) objConsume).getIme();
                ProvidableCompositionLocal<WindowInsets> localWindowInsets2 = WindowInsetsKt.getLocalWindowInsets();
                ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composer.consume(localWindowInsets2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                WindowInsets.Type navigationBars = ((WindowInsets) objConsume2).getNavigationBars();
                composer.startReplaceableGroup(-3686552);
                ComposerKt.sourceInformation(composer, "C(remember)P(1,2):Composables.kt#9igjgp");
                boolean zChanged = composer.changed(ime) | composer.changed(navigationBars);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = WindowInsetsTypeKt.derivedWindowInsetsTypeOf(ime, navigationBars);
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                Modifier modifierPadding = androidx.compose.foundation.layout.PaddingKt.padding(composed, PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw((WindowInsets.Type) objRememberedValue, true, false, true, true, 0.0f, 0.0f, 0.0f, 0.0f, composer, 27696, 484));
                composer.endReplaceableGroup();
                return modifierPadding;
            }
        }, 1, null);
    }

    @Deprecated(message = "Replaced with rememberInsetsPaddingValues()", replaceWith = @ReplaceWith(expression = "rememberInsetsPaddingValues(\n            insets = this,\n            applyStart = start,\n            applyTop = top,\n            applyEnd = end,\n            applyBottom = bottom,\n            additionalStart = additionalHorizontal,\n            additionalTop = additionalVertical,\n            additionalEnd = additionalHorizontal,\n            additionalBottom = additionalVertical\n        )", imports = {"com.google.accompanist.insets.rememberInsetsPaddingValues"}))
    /* JADX INFO: renamed from: toPaddingValues-nbWgWpA, reason: not valid java name */
    public static final PaddingValues m11570toPaddingValuesnbWgWpA(WindowInsets.Type toPaddingValues, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(toPaddingValues, "$this$toPaddingValues");
        composer.startReplaceableGroup(563104912);
        ComposerKt.sourceInformation(composer, "C(toPaddingValues)P(4,5,3,2,0:c#ui.unit.Dp,1:c#ui.unit.Dp)");
        if ((i2 & 1) != 0) {
            z = true;
        }
        boolean z5 = (i2 & 2) != 0 ? true : z2;
        boolean z6 = (i2 & 4) != 0 ? true : z3;
        boolean z7 = (i2 & 8) != 0 ? true : z4;
        float fM9424constructorimpl = (i2 & 16) != 0 ? Dp.m9424constructorimpl(0.0f) : f;
        float fM9424constructorimpl2 = (i2 & 32) != 0 ? Dp.m9424constructorimpl(0.0f) : f2;
        int i3 = i << 6;
        PaddingValues paddingValuesM11569rememberInsetsPaddingValuess2pLCVw = m11569rememberInsetsPaddingValuess2pLCVw(toPaddingValues, z, z5, z6, z7, fM9424constructorimpl, fM9424constructorimpl2, fM9424constructorimpl, fM9424constructorimpl2, composer, (i & 4194302) | (29360128 & i3) | (i3 & 234881024), 0);
        composer.endReplaceableGroup();
        return paddingValuesM11569rememberInsetsPaddingValuess2pLCVw;
    }

    @Deprecated(message = "Replaced with rememberInsetsPaddingValues()", replaceWith = @ReplaceWith(expression = "rememberInsetsPaddingValues(\n            insets = this,\n            applyStart = start,\n            applyTop = top,\n            applyEnd = end,\n            applyBottom = bottom,\n            additionalStart = additionalStart,\n            additionalTop = additionalTop,\n            additionalEnd = additionalEnd,\n            additionalBottom = additionalBottom\n        )", imports = {"com.google.accompanist.insets.rememberInsetsPaddingValues"}))
    /* JADX INFO: renamed from: toPaddingValues-s2pLCVw, reason: not valid java name */
    public static final PaddingValues m11571toPaddingValuess2pLCVw(WindowInsets.Type toPaddingValues, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, float f3, float f4, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(toPaddingValues, "$this$toPaddingValues");
        composer.startReplaceableGroup(563106599);
        ComposerKt.sourceInformation(composer, "C(toPaddingValues)P(6,7,5,4,2:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp)");
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        }
        if ((i2 & 8) != 0) {
            z4 = true;
        }
        if ((i2 & 16) != 0) {
            f = Dp.m9424constructorimpl(0.0f);
        }
        if ((i2 & 32) != 0) {
            f2 = Dp.m9424constructorimpl(0.0f);
        }
        if ((i2 & 64) != 0) {
            f3 = Dp.m9424constructorimpl(0.0f);
        }
        if ((i2 & 128) != 0) {
            f4 = Dp.m9424constructorimpl(0.0f);
        }
        PaddingValues paddingValuesM11569rememberInsetsPaddingValuess2pLCVw = m11569rememberInsetsPaddingValuess2pLCVw(toPaddingValues, z, z2, z3, z4, f, f2, f3, f4, composer, i & 268435454, 0);
        composer.endReplaceableGroup();
        return paddingValuesM11569rememberInsetsPaddingValuess2pLCVw;
    }

    /* JADX INFO: renamed from: rememberInsetsPaddingValues-s2pLCVw, reason: not valid java name */
    public static final PaddingValues m11569rememberInsetsPaddingValuess2pLCVw(Insets insets, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, float f3, float f4, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        composer.startReplaceableGroup(1008551796);
        ComposerKt.sourceInformation(composer, "C(rememberInsetsPaddingValues)P(8,6,7,5,4,2:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp)");
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            z3 = true;
        }
        if ((i2 & 16) != 0) {
            z4 = true;
        }
        if ((i2 & 32) != 0) {
            f = Dp.m9424constructorimpl(0.0f);
        }
        if ((i2 & 64) != 0) {
            f2 = Dp.m9424constructorimpl(0.0f);
        }
        if ((i2 & 128) != 0) {
            f3 = Dp.m9424constructorimpl(0.0f);
        }
        if ((i2 & 256) != 0) {
            f4 = Dp.m9424constructorimpl(0.0f);
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Density density = (Density) objConsume;
        composer.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(composer, "C(remember)P(1,2):Composables.kt#9igjgp");
        boolean zChanged = composer.changed(density) | composer.changed(insets);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new InsetsPaddingValues(insets, density);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        InsetsPaddingValues insetsPaddingValues = (InsetsPaddingValues) objRememberedValue;
        insetsPaddingValues.setApplyStart(z);
        insetsPaddingValues.setApplyTop(z2);
        insetsPaddingValues.setApplyEnd(z3);
        insetsPaddingValues.setApplyBottom(z4);
        insetsPaddingValues.m11562setAdditionalStart0680j_4(f);
        insetsPaddingValues.m11563setAdditionalTop0680j_4(f2);
        insetsPaddingValues.m11561setAdditionalEnd0680j_4(f3);
        insetsPaddingValues.m11560setAdditionalBottom0680j_4(f4);
        composer.endReplaceableGroup();
        return insetsPaddingValues;
    }
}
