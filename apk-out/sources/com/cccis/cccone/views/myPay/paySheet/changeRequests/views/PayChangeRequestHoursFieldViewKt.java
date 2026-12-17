package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.PayChangeFieldViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.LaborHoursViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PayChangeRequestHoursFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\f\u0010\f\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002"}, d2 = {"HoursFieldView", "", "vm", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestHoursFieldVM;", "hourVM", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "action", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestHoursFieldVM;Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview_HoursFieldView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "selectedLaborTime", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestHoursFieldViewKt {
    static final Unit HoursFieldView$lambda$3(PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM, LaborHoursViewModel laborHoursViewModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        HoursFieldView(payChangeRequestHoursFieldVM, laborHoursViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_HoursFieldView$lambda$0(int i, Composer composer, int i2) {
        Preview_HoursFieldView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void HoursFieldView(final PayChangeRequestHoursFieldVM vm, final LaborHoursViewModel hourVM, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State stateCollectAsState;
        boolean zChangedInstance;
        PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1 payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue;
        boolean z2;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(hourVM, "hourVM");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1729322489);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HoursFieldView)N(vm,hourVM,action)22@973L16,24@1029L62,24@995L96,31@1197L40,28@1097L146:PayChangeRequestHoursFieldView.kt#waqws");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(hourVM) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function2 = function1;
            } else {
                if (i4 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1729322489, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.HoursFieldView (PayChangeRequestHoursFieldView.kt:21)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(hourVM.getSelectedLaborTimeFlow(), null, composerStartRestartGroup, 0, 1);
                Double dHoursFieldView$lambda$0 = HoursFieldView$lambda$0(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 273439429, "CC(remember):PayChangeRequestHoursFieldView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState);
                payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue = new PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1(vm, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(dHoursFieldView$lambda$0, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(180.0f));
                PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM = vm;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 273444783, "CC(remember):PayChangeRequestHoursFieldView.kt#9igjgp");
                z2 = (i3 & 896) == 256;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestHoursFieldViewKt.HoursFieldView$lambda$2$0(function2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PayChangeFieldViewKt.PayChangeFieldView(modifierM2095width3ABfNKs, payChangeRequestHoursFieldVM, null, (Function0) objRememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PayChangeRequestHoursFieldViewKt.HoursFieldView$lambda$3(vm, hourVM, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            function2 = function1;
        } else {
            if (i4 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1729322489, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.HoursFieldView (PayChangeRequestHoursFieldView.kt:21)");
            }
            stateCollectAsState = SnapshotStateKt.collectAsState(hourVM.getSelectedLaborTimeFlow(), null, composerStartRestartGroup, 0, 1);
            Double dHoursFieldView$lambda$1 = HoursFieldView$lambda$0(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 273439429, "CC(remember):PayChangeRequestHoursFieldView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState);
            payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue = new PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1(vm, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue);
            } else {
                payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue = new PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1(vm, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(dHoursFieldView$lambda$1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) payChangeRequestHoursFieldViewKt$HoursFieldView$1$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(180.0f));
            PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM2 = vm;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 273444783, "CC(remember):PayChangeRequestHoursFieldView.kt#9igjgp");
            if ((i3 & 896) == 256) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PayChangeRequestHoursFieldViewKt.HoursFieldView$lambda$2$0(function2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PayChangeRequestHoursFieldViewKt.HoursFieldView$lambda$2$0(function2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PayChangeFieldViewKt.PayChangeFieldView(modifierM2095width3ABfNKs2, payChangeRequestHoursFieldVM2, null, (Function0) objRememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestHoursFieldViewKt.HoursFieldView$lambda$3(vm, hourVM, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoursFieldView$lambda$2$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_HoursFieldView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1528560548);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_HoursFieldView)41@1327L400:PayChangeRequestHoursFieldView.kt#waqws");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528560548, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.Preview_HoursFieldView (PayChangeRequestHoursFieldView.kt:40)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, null, 0.0f, ComposableSingletons$PayChangeRequestHoursFieldViewKt.INSTANCE.m11135getLambda$444930656$androidApp(), composerStartRestartGroup, 1572870, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestHoursFieldViewKt.Preview_HoursFieldView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double HoursFieldView$lambda$0(State<Double> state) {
        return state.getValue();
    }
}
