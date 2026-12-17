package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDropDownFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestDropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"PayChangeRequestDropDownView", "", "model", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;", "action", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview_PayChangeRequestDropDownView", "(Landroidx/compose/runtime/Composer;I)V", "Preview_PayChangeRequestDropDownViewDisabled", "androidApp", "isFocus", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestDropDownViewKt {
    static final Unit PayChangeRequestDropDownView$lambda$3(PayChangeRequestDropDownFieldVM payChangeRequestDropDownFieldVM, Function0 function0, int i, int i2, Composer composer, int i3) {
        PayChangeRequestDropDownView(payChangeRequestDropDownFieldVM, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_PayChangeRequestDropDownView$lambda$0(int i, Composer composer, int i2) {
        Preview_PayChangeRequestDropDownView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_PayChangeRequestDropDownViewDisabled$lambda$0(int i, Composer composer, int i2) {
        Preview_PayChangeRequestDropDownViewDisabled(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PayChangeRequestDropDownView(final PayChangeRequestDropDownFieldVM model, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1219339935);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayChangeRequestDropDownView)N(model,action)26@1159L16,30@1244L520,45@1783L20,28@1181L628:PayChangeRequestDropDownView.kt#waqws");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219339935, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownView (PayChangeRequestDropDownView.kt:25)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            PayChangeRequestDropDownFieldVM payChangeRequestDropDownFieldVM = model;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2121597975, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView$lambda$1(model, stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 740419189, "CC(remember):PayChangeRequestDropDownView.kt#9igjgp");
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView$lambda$2$0(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PayChangeFieldViewKt.PayChangeFieldView(null, payChangeRequestDropDownFieldVM, composableLambdaRememberComposableLambda, (Function0) objRememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView$lambda$3(model, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PayChangeRequestDropDownView$lambda$1(PayChangeRequestDropDownFieldVM payChangeRequestDropDownFieldVM, State state, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "C32@1290L60,31@1258L496:PayChangeRequestDropDownView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2121597975, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownView.<anonymous> (PayChangeRequestDropDownView.kt:31)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_diagnostic_chevron_right, composer, 0);
            if (PayChangeRequestDropDownView$lambda$0(state)) {
                jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
            } else {
                jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getMidGrey(), (!payChangeRequestDropDownFieldVM.getIsEnabled() || payChangeRequestDropDownFieldVM.getIsReadOnly()) ? 0.5f : 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            IconKt.m3073Iconww6aTOc(painterPainterResource, (String) null, RotateKt.rotate(SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(2.0f), 0.0f, 11, null), Dp.m9424constructorimpl(10.0f)), 90.0f), jM6586copywmQWz5c$default, composer, Painter.$stable | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PayChangeRequestDropDownView$lambda$2$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_PayChangeRequestDropDownView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-402804365);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PayChangeRequestDropDownView)52@1906L203:PayChangeRequestDropDownView.kt#waqws");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-402804365, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.Preview_PayChangeRequestDropDownView (PayChangeRequestDropDownView.kt:51)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, null, 0.0f, ComposableSingletons$PayChangeRequestDropDownViewKt.INSTANCE.getLambda$2065222839$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestDropDownViewKt.Preview_PayChangeRequestDropDownView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_PayChangeRequestDropDownViewDisabled(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(123460367);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PayChangeRequestDropDownViewDisabled)64@2214L438:PayChangeRequestDropDownView.kt#waqws");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(123460367, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.Preview_PayChangeRequestDropDownViewDisabled (PayChangeRequestDropDownView.kt:63)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, null, 0.0f, ComposableSingletons$PayChangeRequestDropDownViewKt.INSTANCE.m11134getLambda$380013997$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestDropDownViewKt.Preview_PayChangeRequestDropDownViewDisabled$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PayChangeRequestDropDownView$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
