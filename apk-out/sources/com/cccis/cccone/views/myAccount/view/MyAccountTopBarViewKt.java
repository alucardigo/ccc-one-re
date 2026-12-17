package com.cccis.cccone.views.myAccount.view;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MyAccountTopBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"MyAccountTopBar", "", "delegate", "Lcom/cccis/cccone/views/myAccount/view/MyAccountViewDelegate;", "(Lcom/cccis/cccone/views/myAccount/view/MyAccountViewDelegate;Landroidx/compose/runtime/Composer;II)V", "Preview_MyAccountTopBar", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountTopBarViewKt {
    static final Unit MyAccountTopBar$lambda$1(MyAccountViewDelegate myAccountViewDelegate, int i, int i2, Composer composer, int i3) {
        MyAccountTopBar(myAccountViewDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_MyAccountTopBar$lambda$1(int i, Composer composer, int i2) {
        Preview_MyAccountTopBar(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MyAccountTopBar(MyAccountViewDelegate myAccountViewDelegate, Composer composer, final int i, final int i2) {
        int i3;
        final MyAccountViewDelegate myAccountViewDelegate2 = myAccountViewDelegate;
        Composer composerStartRestartGroup = composer.startRestartGroup(1354312173);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyAccountTopBar)N(delegate)31@1192L39,32@1258L46,47@1737L353,35@1337L914:MyAccountTopBarView.kt#qsb34h");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(myAccountViewDelegate2) : composerStartRestartGroup.changedInstance(myAccountViewDelegate2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                myAccountViewDelegate2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1354312173, i3, -1, "com.cccis.cccone.views.myAccount.view.MyAccountTopBar (MyAccountTopBarView.kt:30)");
            }
            final Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_nav_home, composerStartRestartGroup, 0);
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.actionbar_elevation, composerStartRestartGroup, 0);
            final float fM9424constructorimpl = Dp.m9424constructorimpl(24.0f);
            AppBarKt.m2920TopAppBarxWeB9s(ComposableSingletons$MyAccountTopBarViewKt.INSTANCE.getLambda$45961137$androidApp(), SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ComposableLambdaKt.rememberComposableLambda(409427635, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountTopBarViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountTopBarViewKt.MyAccountTopBar$lambda$0(myAccountViewDelegate2, fM9424constructorimpl, painterPainterResource, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), fDimensionResource, composerStartRestartGroup, 221622, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountTopBarViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountTopBarViewKt.MyAccountTopBar$lambda$1(myAccountViewDelegate2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MyAccountTopBar$lambda$0(final MyAccountViewDelegate myAccountViewDelegate, final float f, final Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@1772L39,49@1825L255,48@1751L329:MyAccountTopBarView.kt#qsb34h");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(409427635, i, -1, "com.cccis.cccone.views.myAccount.view.MyAccountTopBar.<anonymous> (MyAccountTopBarView.kt:48)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1677032838, "CC(remember):MyAccountTopBarView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myAccountViewDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountTopBarViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyAccountTopBarViewKt.MyAccountTopBar$lambda$0$0$0(myAccountViewDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1213072305, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountTopBarViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountTopBarViewKt.MyAccountTopBar$lambda$0$1(f, painter, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit MyAccountTopBar$lambda$0$0$0(MyAccountViewDelegate myAccountViewDelegate) {
        if (myAccountViewDelegate != null) {
            myAccountViewDelegate.onSideMenuButtonClicked();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyAccountTopBar$lambda$0$1(float f, Painter painter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@1843L223:MyAccountTopBarView.kt#qsb34h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1213072305, i, -1, "com.cccis.cccone.views.myAccount.view.MyAccountTopBar.<anonymous>.<anonymous> (MyAccountTopBarView.kt:50)");
            }
            IconKt.m3073Iconww6aTOc(painter, "", SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, f), f), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_MyAccountTopBar(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(29810963);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_MyAccountTopBar)71@2420L2,71@2402L55:MyAccountTopBarView.kt#qsb34h");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(29810963, i, -1, "com.cccis.cccone.views.myAccount.view.Preview_MyAccountTopBar (MyAccountTopBarView.kt:70)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1416433899, "CC(remember):MyAccountTopBarView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountTopBarViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3180SurfaceLPr_se0((Function0) objRememberedValue, null, false, null, 0L, 0L, null, 0.0f, null, ComposableSingletons$MyAccountTopBarViewKt.INSTANCE.getLambda$1532832812$androidApp(), composerStartRestartGroup, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountTopBarViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountTopBarViewKt.Preview_MyAccountTopBar$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
