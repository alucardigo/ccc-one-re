package com.cccis.cccone.views.myPay.dashboard.dashCards;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayTopBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a#\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"MyPayTopBarView", "", "delegate", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;", "allowMyPayDebug", "", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;ZLandroidx/compose/runtime/Composer;II)V", "Preview_MyPayTopBar", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyPayTopBarViewKt {
    static final Unit MyPayTopBarView$lambda$2(MyPayDashboardDelegate myPayDashboardDelegate, boolean z, int i, int i2, Composer composer, int i3) {
        MyPayTopBarView(myPayDashboardDelegate, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_MyPayTopBar$lambda$1(int i, Composer composer, int i2) {
        Preview_MyPayTopBar(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public static final void MyPayTopBarView(MyPayDashboardDelegate myPayDashboardDelegate, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final boolean z4;
        final MyPayDashboardDelegate myPayDashboardDelegate2 = myPayDashboardDelegate;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2109067691);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyPayTopBarView)N(delegate,allowMyPayDebug)33@1301L39,34@1360L34,35@1421L46,50@1896L353,62@2269L609,38@1500L1539:MyPayTopBarView.kt#2fsww8");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(myPayDashboardDelegate2) : composerStartRestartGroup.changedInstance(myPayDashboardDelegate2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    myPayDashboardDelegate2 = null;
                }
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2109067691, i3, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarView (MyPayTopBarView.kt:32)");
                }
                final Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_nav_home, composerStartRestartGroup, 0);
                final Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ic_add, composerStartRestartGroup, 0);
                float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
                final float fM9424constructorimpl = Dp.m9424constructorimpl(23.0f);
                long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                long jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f));
                Function2<Composer, Integer, Unit> function2M11119getLambda$76395495$androidApp = ComposableSingletons$MyPayTopBarViewKt.INSTANCE.m11119getLambda$76395495$androidApp();
                MyPayDashboardDelegate myPayDashboardDelegate3 = myPayDashboardDelegate2;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(309466907, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayTopBarViewKt.MyPayTopBarView$lambda$0(myPayDashboardDelegate2, fM9424constructorimpl, painterPainterResource, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1608864836, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MyPayTopBarViewKt.MyPayTopBarView$lambda$1(z4, painterPainterResource2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                boolean z5 = z4;
                AppBarKt.m2920TopAppBarxWeB9s(function2M11119getLambda$76395495$androidApp, modifierM2076height3ABfNKs, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, jM6624getWhite0d7_KjU, jM6624getWhite0d7_KjU2, fDimensionResource, composerStartRestartGroup, 224694, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z5;
                myPayDashboardDelegate2 = myPayDashboardDelegate3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayTopBarViewKt.MyPayTopBarView$lambda$2(myPayDashboardDelegate2, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                myPayDashboardDelegate2 = null;
            }
            if (i5 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2109067691, i3, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarView (MyPayTopBarView.kt:32)");
            }
            final Painter painterPainterResource3 = PainterResources_androidKt.painterResource(R.drawable.ic_nav_home, composerStartRestartGroup, 0);
            final Painter painterPainterResource4 = PainterResources_androidKt.painterResource(R.drawable.ic_add, composerStartRestartGroup, 0);
            float fDimensionResource2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
            final float fM9424constructorimpl2 = Dp.m9424constructorimpl(23.0f);
            long jM6624getWhite0d7_KjU3 = Color.INSTANCE.m6624getWhite0d7_KjU();
            long jM6624getWhite0d7_KjU4 = Color.INSTANCE.m6624getWhite0d7_KjU();
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f));
            Function2<Composer, Integer, Unit> function2M11119getLambda$76395495$androidApp2 = ComposableSingletons$MyPayTopBarViewKt.INSTANCE.m11119getLambda$76395495$androidApp();
            MyPayDashboardDelegate myPayDashboardDelegate4 = myPayDashboardDelegate2;
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(309466907, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayTopBarViewKt.MyPayTopBarView$lambda$0(myPayDashboardDelegate2, fM9424constructorimpl2, painterPainterResource3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1608864836, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MyPayTopBarViewKt.MyPayTopBarView$lambda$1(z4, painterPainterResource4, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            boolean z6 = z4;
            AppBarKt.m2920TopAppBarxWeB9s(function2M11119getLambda$76395495$androidApp2, modifierM2076height3ABfNKs2, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, jM6624getWhite0d7_KjU3, jM6624getWhite0d7_KjU4, fDimensionResource2, composerStartRestartGroup, 224694, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z6;
            myPayDashboardDelegate2 = myPayDashboardDelegate4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayTopBarViewKt.MyPayTopBarView$lambda$2(myPayDashboardDelegate2, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MyPayTopBarView$lambda$0(final MyPayDashboardDelegate myPayDashboardDelegate, final float f, final Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@1931L39,52@1984L255,51@1910L329:MyPayTopBarView.kt#2fsww8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(309466907, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarView.<anonymous> (MyPayTopBarView.kt:51)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1044955362, "CC(remember):MyPayTopBarView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myPayDashboardDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyPayTopBarViewKt.MyPayTopBarView$lambda$0$0$0(myPayDashboardDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, ComposableLambdaKt.rememberComposableLambda(845544631, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayTopBarViewKt.MyPayTopBarView$lambda$0$1(f, painter, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayTopBarView$lambda$0$0$0(MyPayDashboardDelegate myPayDashboardDelegate) {
        if (myPayDashboardDelegate != null) {
            myPayDashboardDelegate.onSideMenuButtonClicked();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayTopBarView$lambda$0$1(float f, Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2002L223:MyPayTopBarView.kt#2fsww8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(845544631, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarView.<anonymous>.<anonymous> (MyPayTopBarView.kt:53)");
            }
            IconKt.m3073Iconww6aTOc(painter, "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, f), f), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MyPayTopBarView$lambda$1(boolean z, final Painter painter, RowScope TopAppBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation(composer, "C:MyPayTopBarView.kt#2fsww8");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1608864836, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarView.<anonymous> (MyPayTopBarView.kt:63)");
            }
            if (z) {
                composer.startReplaceGroup(-2142641878);
                ComposerKt.sourceInformation(composer, "64@2343L3,64@2348L506,64@2322L532");
                ComposerKt.sourceInformationMarkerStart(composer, -69116793, "CC(remember):MyPayTopBarView.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, ComposableLambdaKt.rememberComposableLambda(885786349, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayTopBarViewKt.MyPayTopBarView$lambda$1$1(painter, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 24582, 14);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2142099874);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayTopBarView$lambda$1$1(Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@2370L180,70@2571L265:MyPayTopBarView.kt#2fsww8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(885786349, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarView.<anonymous>.<anonymous> (MyPayTopBarView.kt:65)");
            }
            IconKt.m3073Iconww6aTOc(painter, "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(36.0f)), Dp.m9424constructorimpl(36.0f)), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            TextKt.m3238Text4IGK_g("Edit", PaddingKt.m2043absolutePaddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(40.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(9), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3510, 3072, 122864);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void Preview_MyPayTopBar(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-391580296);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_MyPayTopBar)92@3212L2,92@3194L77:MyPayTopBarView.kt#2fsww8");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-391580296, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.Preview_MyPayTopBar (MyPayTopBarView.kt:91)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1648459194, "CC(remember):MyPayTopBarView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3180SurfaceLPr_se0((Function0) objRememberedValue, null, false, null, 0L, 0L, null, 0.0f, null, ComposableSingletons$MyPayTopBarViewKt.INSTANCE.getLambda$1098262463$androidApp(), composerStartRestartGroup, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayTopBarViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayTopBarViewKt.Preview_MyPayTopBar$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
