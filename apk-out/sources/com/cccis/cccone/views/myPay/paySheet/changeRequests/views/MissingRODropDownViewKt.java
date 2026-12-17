package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingROVM;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MissingRODropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"MissingRODropDownView", "", "model", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingROVM;", "action", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingROVM;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview_MissingRODropDownView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "text", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MissingRODropDownViewKt {
    static final Unit MissingRODropDownView$lambda$7(PayChangeMissingROVM payChangeMissingROVM, Function0 function0, int i, int i2, Composer composer, int i3) {
        MissingRODropDownView(payChangeMissingROVM, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_MissingRODropDownView$lambda$0(int i, Composer composer, int i2) {
        Preview_MissingRODropDownView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0125  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public static final void MissingRODropDownView(final PayChangeMissingROVM model, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        Composer composer2;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function3;
        boolean z2;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(1333923146);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MissingRODropDownView)N(model,action)24@1041L16,25@1101L16,26@1159L16,27@1207L16,34@1393L706,54@2121L295,62@2435L20,29@1229L1232:MissingRODropDownView.kt#waqws");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function2 = function1;
            } else {
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1333923146, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownView (MissingRODropDownView.kt:23)");
                }
                State stateCollectAsState = SnapshotStateKt.collectAsState(model.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState2 = SnapshotStateKt.collectAsState(model.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState3 = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState4 = SnapshotStateKt.collectAsState(model.getTextFlow(), null, composerStartRestartGroup, 0, 1);
                String label = model.getLabel();
                boolean zMissingRODropDownView$lambda$0 = MissingRODropDownView$lambda$0(stateCollectAsState);
                boolean zMissingRODropDownView$lambda$1 = MissingRODropDownView$lambda$1(stateCollectAsState2);
                boolean zMissingRODropDownView$lambda$2 = MissingRODropDownView$lambda$2(stateCollectAsState3);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1871063781, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MissingRODropDownViewKt.MissingRODropDownView$lambda$4(model, stateCollectAsState4, stateCollectAsState3, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-921653840, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MissingRODropDownViewKt.MissingRODropDownView$lambda$5(model, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1999937822, "CC(remember):MissingRODropDownView.kt#9igjgp");
                z2 = (i3 & 112) == 32;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MissingRODropDownViewKt.MissingRODropDownView$lambda$6$0(function3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                function2 = function3;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label, null, null, zMissingRODropDownView$lambda$0, zMissingRODropDownView$lambda$1, zMissingRODropDownView$lambda$2, false, null, 0L, 0L, null, null, false, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function0) objRememberedValue, composer2, 0, 14155776, 65079);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MissingRODropDownViewKt.MissingRODropDownView$lambda$7(model, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function2 = function1;
        } else {
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1333923146, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownView (MissingRODropDownView.kt:23)");
            }
            State stateCollectAsState5 = SnapshotStateKt.collectAsState(model.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState6 = SnapshotStateKt.collectAsState(model.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState7 = SnapshotStateKt.collectAsState(model.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState8 = SnapshotStateKt.collectAsState(model.getTextFlow(), null, composerStartRestartGroup, 0, 1);
            String label2 = model.getLabel();
            boolean zMissingRODropDownView$lambda$3 = MissingRODropDownView$lambda$0(stateCollectAsState5);
            boolean zMissingRODropDownView$lambda$4 = MissingRODropDownView$lambda$1(stateCollectAsState6);
            boolean zMissingRODropDownView$lambda$5 = MissingRODropDownView$lambda$2(stateCollectAsState7);
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1871063781, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MissingRODropDownViewKt.MissingRODropDownView$lambda$4(model, stateCollectAsState8, stateCollectAsState7, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-921653840, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MissingRODropDownViewKt.MissingRODropDownView$lambda$5(model, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1999937822, "CC(remember):MissingRODropDownView.kt#9igjgp");
            if ((i3 & 112) == 32) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MissingRODropDownViewKt.MissingRODropDownView$lambda$6$0(function3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MissingRODropDownViewKt.MissingRODropDownView$lambda$6$0(function3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            function2 = function3;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label2, null, null, zMissingRODropDownView$lambda$3, zMissingRODropDownView$lambda$4, zMissingRODropDownView$lambda$5, false, null, 0L, 0L, null, null, false, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, (Function0) objRememberedValue, composer2, 0, 14155776, 65079);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MissingRODropDownViewKt.MissingRODropDownView$lambda$7(model, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MissingRODropDownView$lambda$4(PayChangeMissingROVM payChangeMissingROVM, State state, State state2, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):MissingRODropDownView.kt#waqws");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1871063781, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownView.<anonymous> (MissingRODropDownView.kt:35)");
            }
            if (!StringsKt.isBlank(MissingRODropDownView$lambda$3(state))) {
                composer.startReplaceGroup(-775469165);
                ComposerKt.sourceInformation(composer, "36@1448L276");
                TextKt.m3238Text4IGK_g(MissingRODropDownView$lambda$3(state), (Modifier) null, Color.m6586copywmQWz5c$default(ColorKt.getPrimaryText(), payChangeMissingROVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(15), (FontStyle) null, payChangeMissingROVM.getIsEnabled() ? FontWeight.INSTANCE.getMedium() : FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131026);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-775156530);
                ComposerKt.sourceInformation(composer, "43@1762L313");
                String placeholder = payChangeMissingROVM.getPlaceholder();
                long sp = TextUnitKt.getSp(15);
                if (MissingRODropDownView$lambda$2(state2)) {
                    jM6586copywmQWz5c$default = ColorsKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), payChangeMissingROVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                TextKt.m3238Text4IGK_g(placeholder, (Modifier) null, jM6586copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131058);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MissingRODropDownView$lambda$5(PayChangeMissingROVM payChangeMissingROVM, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2168L45,55@2135L271:MissingRODropDownView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-921653840, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownView.<anonymous> (MissingRODropDownView.kt:55)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_ro_search, composer, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(14.0f)), (Alignment) null, (ContentScale) null, (!payChangeMissingROVM.getIsEnabled() || payChangeMissingROVM.getIsReadOnly()) ? 0.5f : 1.0f, (ColorFilter) null, composer, Painter.$stable | 432, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MissingRODropDownView$lambda$6$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_MissingRODropDownView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-248993901);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_MissingRODropDownView)70@2552L185:MissingRODropDownView.kt#waqws");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-248993901, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.Preview_MissingRODropDownView (MissingRODropDownView.kt:69)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, null, 0.0f, ComposableSingletons$MissingRODropDownViewKt.INSTANCE.m11133getLambda$1043396137$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MissingRODropDownViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MissingRODropDownViewKt.Preview_MissingRODropDownView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MissingRODropDownView$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean MissingRODropDownView$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean MissingRODropDownView$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final String MissingRODropDownView$lambda$3(State<String> state) {
        return state.getValue();
    }
}
