package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivityKt;
import com.cccis.cccone.views.myPay.paySheet.PaysheetContext;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.framework.ui.R;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTopBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a+\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\t\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\t\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\t¨\u0006\r"}, d2 = {"PaysheetTopBarView", "", LinkHeader.Parameters.Title, "", "isFlat", "", "showAddChangeRequest", "(Ljava/lang/String;ZZLandroidx/compose/runtime/Composer;II)V", "PayRequestsButton", "(Landroidx/compose/runtime/Composer;I)V", "Preview_PayRequestsButton", "Preview_PaysheetTopBarView_NoFilter", "Preview_PaysheetTopBarView_WFilter", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetTopBarViewKt {
    static final Unit PayRequestsButton$lambda$3(int i, Composer composer, int i2) {
        PayRequestsButton(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaysheetTopBarView$lambda$3(String str, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        PaysheetTopBarView(str, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_PayRequestsButton$lambda$0(int i, Composer composer, int i2) {
        Preview_PayRequestsButton(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_PaysheetTopBarView_NoFilter$lambda$1(int i, Composer composer, int i2) {
        Preview_PaysheetTopBarView_NoFilter(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_PaysheetTopBarView_WFilter$lambda$1(int i, Composer composer, int i2) {
        Preview_PaysheetTopBarView_WFilter(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void PaysheetTopBarView(String str, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        final String str3;
        final boolean z6;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final String str4;
        boolean z8;
        final boolean z9;
        float fDimensionResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(1472805227);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaysheetTopBarView)N(title,isFlat,showAddChangeRequest)48@2127L7,49@2154L66,54@2375L339,65@2741L341,76@3102L101,53@2348L1016:PaysheetTopBarView.kt#tdvc4k");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                z3 = z;
                i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    str3 = str2;
                    z6 = z3;
                    z7 = z4;
                } else {
                    if (i6 != 0) {
                        str4 = "Worksheet";
                    } else {
                        str4 = str2;
                    }
                    if (i7 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1472805227, i3, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView (PaysheetTopBarView.kt:47)");
                    }
                    ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localNavController);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final NavHostController navHostController = (NavHostController) objConsume;
                    final Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composerStartRestartGroup, 0);
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(-1973374643);
                        composerStartRestartGroup.endReplaceGroup();
                        fDimensionResource = Dp.m9424constructorimpl(0.0f);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1973374343);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "50@2269L46");
                        fDimensionResource = PrimitiveResources_androidKt.dimensionResource(com.cccis.cccone.R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    float f = fDimensionResource;
                    final float fM9424constructorimpl = Dp.m9424constructorimpl(18.0f);
                    String str5 = str4;
                    boolean z10 = z8;
                    boolean z11 = z9;
                    AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-789489873, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$0(str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(-403627471, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$1(navHostController, fM9424constructorimpl, painterPainterResource, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(895770458, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$2(z9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), f, composerStartRestartGroup, 224694, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str5;
                    z6 = z10;
                    z7 = z11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$3(str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z4 = z2;
            if ((i3 & 147) != 146) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                z6 = z3;
                z7 = z4;
            } else {
                if (i6 != 0) {
                    str4 = "Worksheet";
                } else {
                    str4 = str2;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1472805227, i3, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView (PaysheetTopBarView.kt:47)");
                }
                ProvidableCompositionLocal<NavHostController> localNavController2 = LocalNavControllerKt.getLocalNavController();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localNavController2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final NavHostController navHostController2 = (NavHostController) objConsume2;
                final Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composerStartRestartGroup, 0);
                if (z8) {
                    composerStartRestartGroup.startReplaceGroup(-1973374643);
                    composerStartRestartGroup.endReplaceGroup();
                    fDimensionResource = Dp.m9424constructorimpl(0.0f);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1973374343);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "50@2269L46");
                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(com.cccis.cccone.R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                float f2 = fDimensionResource;
                final float fM9424constructorimpl2 = Dp.m9424constructorimpl(18.0f);
                String str6 = str4;
                boolean z12 = z8;
                boolean z13 = z9;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-789489873, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$0(str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(-403627471, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$1(navHostController2, fM9424constructorimpl2, painterPainterResource2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(895770458, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$2(z9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), f2, composerStartRestartGroup, 224694, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str6;
                z6 = z12;
                z7 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$3(str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z3 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                z6 = z3;
                z7 = z4;
            } else {
                if (i6 != 0) {
                    str4 = "Worksheet";
                } else {
                    str4 = str2;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1472805227, i3, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView (PaysheetTopBarView.kt:47)");
                }
                ProvidableCompositionLocal<NavHostController> localNavController3 = LocalNavControllerKt.getLocalNavController();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localNavController3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final NavHostController navHostController3 = (NavHostController) objConsume3;
                final Painter painterPainterResource3 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composerStartRestartGroup, 0);
                if (z8) {
                    composerStartRestartGroup.startReplaceGroup(-1973374643);
                    composerStartRestartGroup.endReplaceGroup();
                    fDimensionResource = Dp.m9424constructorimpl(0.0f);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1973374343);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "50@2269L46");
                    fDimensionResource = PrimitiveResources_androidKt.dimensionResource(com.cccis.cccone.R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                float f3 = fDimensionResource;
                final float fM9424constructorimpl3 = Dp.m9424constructorimpl(18.0f);
                String str7 = str4;
                boolean z14 = z8;
                boolean z15 = z9;
                AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-789489873, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$0(str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(-403627471, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$1(navHostController3, fM9424constructorimpl3, painterPainterResource3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(895770458, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$2(z9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), f3, composerStartRestartGroup, 224694, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str7;
                z6 = z14;
                z7 = z15;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$3(str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z4 = z2;
        if ((i3 & 147) != 146) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str2;
            z6 = z3;
            z7 = z4;
        } else {
            if (i6 != 0) {
                str4 = "Worksheet";
            } else {
                str4 = str2;
            }
            if (i7 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1472805227, i3, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView (PaysheetTopBarView.kt:47)");
            }
            ProvidableCompositionLocal<NavHostController> localNavController4 = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localNavController4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController4 = (NavHostController) objConsume4;
            final Painter painterPainterResource4 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composerStartRestartGroup, 0);
            if (z8) {
                composerStartRestartGroup.startReplaceGroup(-1973374643);
                composerStartRestartGroup.endReplaceGroup();
                fDimensionResource = Dp.m9424constructorimpl(0.0f);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1973374343);
                ComposerKt.sourceInformation(composerStartRestartGroup, "50@2269L46");
                fDimensionResource = PrimitiveResources_androidKt.dimensionResource(com.cccis.cccone.R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f4 = fDimensionResource;
            final float fM9424constructorimpl4 = Dp.m9424constructorimpl(18.0f);
            String str8 = str4;
            boolean z16 = z8;
            boolean z17 = z9;
            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(-789489873, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$0(str4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(-403627471, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$1(navHostController4, fM9424constructorimpl4, painterPainterResource4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(895770458, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$2(z9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), f4, composerStartRestartGroup, 224694, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str8;
            z6 = z16;
            z7 = z17;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$3(str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PaysheetTopBarView$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C55@2389L315:PaysheetTopBarView.kt#tdvc4k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-789489873, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView.<anonymous> (PaysheetTopBarView.kt:55)");
            }
            TextKt.m3238Text4IGK_g(str, PaddingKt.m2043absolutePaddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null), ColorKt.getPrimaryText(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200112, 3120, 120784);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PaysheetTopBarView$lambda$1(final NavHostController navHostController, final float f, final Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2776L36,66@2814L258,66@2755L317:PaysheetTopBarView.kt#tdvc4k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-403627471, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView.<anonymous> (PaysheetTopBarView.kt:66)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1338941835, "CC(remember):PaysheetTopBarView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$1$0$0(navHostController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, ComposableLambdaKt.rememberComposableLambda(132450253, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.PaysheetTopBarView$lambda$1$1(f, painter, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetTopBarView$lambda$1$0$0(NavHostController navHostController) {
        LocalNavControllerKt.popStackOrFinish(navHostController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetTopBarView$lambda$1$1(float f, Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@2832L226:PaysheetTopBarView.kt#tdvc4k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132450253, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView.<anonymous>.<anonymous> (PaysheetTopBarView.kt:67)");
            }
            IconKt.m3073Iconww6aTOc(painter, "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, f), f), ColorKt.getSecondaryText(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PaysheetTopBarView$lambda$2(boolean z, RowScope TopAppBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation(composer, "C:PaysheetTopBarView.kt#tdvc4k");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(895770458, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarView.<anonymous> (PaysheetTopBarView.kt:77)");
            }
            if (z) {
                composer.startReplaceGroup(1265945493);
                ComposerKt.sourceInformation(composer, "78@3160L19");
                PayRequestsButton(composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1265994504);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void PayRequestsButton(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1728402908);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayRequestsButton)90@3453L7,95@3548L39,97@3673L164,92@3466L1133:PaysheetTopBarView.kt#tdvc4k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1728402908, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.PayRequestsButton (PaysheetTopBarView.kt:89)");
            }
            ProvidableCompositionLocal<PaysheetContext> localPaysheetContext = PaysheetActivityKt.getLocalPaysheetContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localPaysheetContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PaysheetContext paysheetContext = (PaysheetContext) objConsume;
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1157143549, "CC(remember):PaysheetTopBarView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IndicationNodeFactory indicationNodeFactoryM3987rippleH2RKhps$default = RippleKt.m3987rippleH2RKhps$default(false, 0.0f, ColorKt.getPrimaryBlue(), 3, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1157139424, "CC(remember):PaysheetTopBarView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(paysheetContext);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetTopBarViewKt.PayRequestsButton$lambda$1$0(paysheetContext);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1486clickableO2vRcR0$default = ClickableKt.m1486clickableO2vRcR0$default(companion, mutableInteractionSource, indicationNodeFactoryM3987rippleH2RKhps$default, false, null, null, (Function0) objRememberedValue2, 28, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1486clickableO2vRcR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1265548807, "C104@3913L680:PaysheetTopBarView.kt#tdvc4k");
            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(2.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR0);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -937302518, "C111@4212L48,110@4180L218,116@4411L172:PaysheetTopBarView.kt#tdvc4k");
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.cccone.R.drawable.ic_add_from_lib, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(14.0f)), ColorKt.getMidGrey(), composerStartRestartGroup, Painter.$stable | 3504, 0);
            TextKt.m3238Text4IGK_g("Pay Requests", (Modifier) null, ColorKt.getMidGrey(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200070, 0, 131026);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.PayRequestsButton$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PayRequestsButton$lambda$1$0(PaysheetContext paysheetContext) {
        PaysheetViewModel paySheetVM = paysheetContext.getPaySheetVM();
        if (paySheetVM != null) {
            paySheetVM.trackAddPaySheetFromTopBarEvent();
        }
        paysheetContext.getViewPayChangeRequest().invoke(null);
        return Unit.INSTANCE;
    }

    private static final void Preview_PayRequestsButton(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1055874053);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PayRequestsButton)130@4721L88:PaysheetTopBarView.kt#tdvc4k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1055874053, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.Preview_PayRequestsButton (PaysheetTopBarView.kt:129)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), null, 0L, 0L, null, 0.0f, ComposableSingletons$PaysheetTopBarViewKt.INSTANCE.getLambda$247544385$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.Preview_PayRequestsButton$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Preview_PaysheetTopBarView_NoFilter(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1119736677);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PaysheetTopBarView_NoFilter)139@4997L2,139@4979L109:PaysheetTopBarView.kt#tdvc4k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1119736677, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.Preview_PaysheetTopBarView_NoFilter (PaysheetTopBarView.kt:138)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1969842585, "CC(remember):PaysheetTopBarView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3180SurfaceLPr_se0((Function0) objRememberedValue, null, false, null, 0L, 0L, null, 0.0f, null, ComposableSingletons$PaysheetTopBarViewKt.INSTANCE.m11150getLambda$912612482$androidApp(), composerStartRestartGroup, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.Preview_PaysheetTopBarView_NoFilter$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Preview_PaysheetTopBarView_WFilter(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(904369115);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PaysheetTopBarView_WFilter)148@5275L2,148@5257L106:PaysheetTopBarView.kt#tdvc4k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(904369115, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.Preview_PaysheetTopBarView_WFilter (PaysheetTopBarView.kt:147)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1515327805, "CC(remember):PaysheetTopBarView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3180SurfaceLPr_se0((Function0) objRememberedValue, null, false, null, 0L, 0L, null, 0.0f, null, ComposableSingletons$PaysheetTopBarViewKt.INSTANCE.m11149getLambda$2070684510$androidApp(), composerStartRestartGroup, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTopBarViewKt.Preview_PaysheetTopBarView_WFilter$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
