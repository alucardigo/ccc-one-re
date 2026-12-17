package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSizeKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ButtonColors;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextFieldColors;
import androidx.compose.material.TextFieldDefaults;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.navigation.NavHostController;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCCommentsTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldKt;
import com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldState;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestCommentsVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDelegate;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDropDownFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldType;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestLaborTypeViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetTopBarViewKt;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.LaborHoursViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.LaborHoursPickerViewKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.accompanist.insets.WindowInsets;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PayChangeRequestView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aG\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u0015\u001aG\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020!X\u008a\u0084\u0002²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"PayChangeRequestView", "", "statusBarHeight", "Landroidx/compose/ui/unit/Dp;", "vm", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;", "changeDelegate", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "PayChangeRequestView-AjpBEmI", "(FLcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Landroidx/compose/runtime/Composer;II)V", "PayChangeRequestContent", "scaffoldState", "Lcom/cccis/cccone/app/ui/compose/component/TwoLayerCCCBottomSheetScaffoldState;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "(Lcom/cccis/cccone/app/ui/compose/component/TwoLayerCCCBottomSheetScaffoldState;Lkotlinx/coroutines/CoroutineScope;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;Landroid/content/Context;Landroidx/compose/ui/focus/FocusManager;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Landroidx/compose/runtime/Composer;I)V", "FieldViewContent", "fieldVM", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestViewModel;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;Lkotlinx/coroutines/CoroutineScope;Lcom/cccis/cccone/app/ui/compose/component/TwoLayerCCCBottomSheetScaffoldState;Landroid/content/Context;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/runtime/Composer;I)V", "MultilineTextBox", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestCommentsVM;", "placeholder", "", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestCommentsVM;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "androidApp", "isAssignedHoursFocused", "", "isUnpaidHoursFocused", "isHoursFocused", "fields", "", "isButtonEnabled", "isFocused", "text"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestViewKt {
    static final Unit FieldViewContent$lambda$6(PayChangeRequestFieldVM payChangeRequestFieldVM, PayChangeRequestViewModel payChangeRequestViewModel, PayChangeRequestDelegate payChangeRequestDelegate, CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, Context context, FocusManager focusManager, int i, Composer composer, int i2) {
        FieldViewContent(payChangeRequestFieldVM, payChangeRequestViewModel, payChangeRequestDelegate, coroutineScope, twoLayerCCCBottomSheetScaffoldState, context, focusManager, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MultilineTextBox$lambda$3(PayChangeRequestCommentsVM payChangeRequestCommentsVM, String str, int i, Composer composer, int i2) {
        MultilineTextBox(payChangeRequestCommentsVM, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PayChangeRequestContent$lambda$3(TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, CoroutineScope coroutineScope, PayChangeRequestViewModel payChangeRequestViewModel, PayChangeRequestDelegate payChangeRequestDelegate, Context context, FocusManager focusManager, LoadingViewController loadingViewController, int i, Composer composer, int i2) {
        PayChangeRequestContent(twoLayerCCCBottomSheetScaffoldState, coroutineScope, payChangeRequestViewModel, payChangeRequestDelegate, context, focusManager, loadingViewController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PayChangeRequestView_AjpBEmI$lambda$7(float f, PayChangeRequestViewModel payChangeRequestViewModel, PayChangeRequestDelegate payChangeRequestDelegate, LoadingViewController loadingViewController, int i, int i2, Composer composer, int i3) {
        m11144PayChangeRequestViewAjpBEmI(f, payChangeRequestViewModel, payChangeRequestDelegate, loadingViewController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: PayChangeRequestView-AjpBEmI, reason: not valid java name */
    public static final void m11144PayChangeRequestViewAjpBEmI(final float f, final PayChangeRequestViewModel vm, PayChangeRequestDelegate payChangeRequestDelegate, final LoadingViewController loadingView, Composer composer, final int i, final int i2) {
        int i3;
        Composer composer2;
        final PayChangeRequestDelegate payChangeRequestDelegate2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Composer composerStartRestartGroup = composer.startRestartGroup(-210327092);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayChangeRequestView)N(statusBarHeight:c#ui.unit.Dp,vm,changeDelegate,loadingView)84@4426L45,85@4488L24,86@4544L7,87@4593L7,88@4673L16,89@4758L16,90@4831L16,94@4945L216,143@6920L6,107@5408L113,113@5551L1281,146@7018L217,92@4853L2382:PayChangeRequestView.kt#waqws");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(vm) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(payChangeRequestDelegate) : composerStartRestartGroup.changedInstance(payChangeRequestDelegate) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(loadingView) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            payChangeRequestDelegate2 = payChangeRequestDelegate;
        } else {
            PayChangeRequestDelegate payChangeRequestDelegate3 = i4 != 0 ? null : payChangeRequestDelegate;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-210327092, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestView (PayChangeRequestView.kt:83)");
            }
            final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState = TwoLayerCCCBottomSheetScaffoldKt.rememberTwoLayerCCCBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume2;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getAssignedHoursFieldVM().isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getUnpaidHoursFieldVM().isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getHoursFieldVM().isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -260849052, "CC(remember):PayChangeRequestView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            PayChangeRequestViewKt$PayChangeRequestView$1$1 payChangeRequestViewKt$PayChangeRequestView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || payChangeRequestViewKt$PayChangeRequestView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                payChangeRequestViewKt$PayChangeRequestView$1$1RememberedValue = new PayChangeRequestViewKt$PayChangeRequestView$1$1(vm, context, focusManager);
                composerStartRestartGroup.updateRememberedValue(payChangeRequestViewKt$PayChangeRequestView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PayChangeRequestDelegate payChangeRequestDelegate4 = payChangeRequestDelegate3;
            composer2 = composerStartRestartGroup;
            TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(PaddingKt.m2048paddingqDBjuR0$default(ComposedModifierKt.composed$default(SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) payChangeRequestViewKt$PayChangeRequestView$1$1RememberedValue), null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$PayChangeRequestView-AjpBEmI$$inlined$imePadding$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer3, Integer num) {
                    return invoke(modifier, composer3, num.intValue());
                }

                public final Modifier invoke(Modifier composed, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(composed, "$this$composed");
                    composer3.startReplaceableGroup(637062173);
                    ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                    ComposerKt.sourceInformationMarkerStart(composer3, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composer3.consume(localWindowInsets);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierPadding = PaddingKt.padding(composed, com.google.accompanist.insets.PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume3).getIme(), true, false, true, true, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 27696, 484));
                    composer3.endReplaceableGroup();
                    return modifierPadding;
                }
            }, 1, null), 0.0f, f, 0.0f, 0.0f, 13, null), coroutineScope, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, ComposableLambdaKt.rememberComposableLambda(2132305832, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestViewKt.PayChangeRequestView_AjpBEmI$lambda$4(vm, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-135102278, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PayChangeRequestViewKt.PayChangeRequestView_AjpBEmI$lambda$5(vm, coroutineScope, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, stateCollectAsState, stateCollectAsState2, stateCollectAsState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1693947545, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PayChangeRequestViewKt.PayChangeRequestView_AjpBEmI$lambda$6(twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, coroutineScope, vm, payChangeRequestDelegate4, context, focusManager, loadingView, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 906169344, 100663296, 24582, 384, 2129393872, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            payChangeRequestDelegate2 = payChangeRequestDelegate4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestViewKt.PayChangeRequestView_AjpBEmI$lambda$7(f, vm, payChangeRequestDelegate2, loadingView, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PayChangeRequestView_AjpBEmI$lambda$4(PayChangeRequestViewModel payChangeRequestViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@5422L89:PayChangeRequestView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2132305832, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestView.<anonymous> (PayChangeRequestView.kt:108)");
            }
            PaysheetTopBarViewKt.PaysheetTopBarView(payChangeRequestViewModel.getTitle(), true, false, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PayChangeRequestView_AjpBEmI$lambda$5(final PayChangeRequestViewModel payChangeRequestViewModel, final CoroutineScope coroutineScope, final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, State state, State state2, State state3, ColumnScope TwoLayerCCCBottomSheetScaffold, Composer composer, int i) {
        LaborHoursViewModel laborHoursVM;
        Intrinsics.checkNotNullParameter(TwoLayerCCCBottomSheetScaffold, "$this$TwoLayerCCCBottomSheetScaffold");
        ComposerKt.sourceInformation(composer, "C114@5565L1257:PayChangeRequestView.kt#waqws");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-135102278, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestView.<anonymous> (PayChangeRequestView.kt:114)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1958429958, "C:PayChangeRequestView.kt#waqws");
            if (PayChangeRequestView_AjpBEmI$lambda$0(state) || PayChangeRequestView_AjpBEmI$lambda$1(state2) || PayChangeRequestView_AjpBEmI$lambda$2(state3)) {
                composer.startReplaceGroup(-1958362689);
                ComposerKt.sourceInformation(composer, "126@6264L233,132@6535L233,122@5947L843");
                if (payChangeRequestViewModel.getAssignedHoursFieldVM().getIsFocused()) {
                    laborHoursVM = payChangeRequestViewModel.getAssignedHoursFieldVM().getLaborHoursVM();
                } else {
                    laborHoursVM = payChangeRequestViewModel.getUnpaidHoursFieldVM().getIsFocused() ? payChangeRequestViewModel.getUnpaidHoursFieldVM().getLaborHoursVM() : payChangeRequestViewModel.getHoursFieldVM().getLaborHoursVM();
                }
                ComposerKt.sourceInformationMarkerStart(composer, 1045215865, "CC(remember):PayChangeRequestView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(payChangeRequestViewModel) | composer.changed(twoLayerCCCBottomSheetScaffoldState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.PayChangeRequestView_AjpBEmI$lambda$5$0$0$0(coroutineScope, payChangeRequestViewModel, twoLayerCCCBottomSheetScaffoldState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1045224537, "CC(remember):PayChangeRequestView.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(payChangeRequestViewModel) | composer.changed(twoLayerCCCBottomSheetScaffoldState);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.PayChangeRequestView_AjpBEmI$lambda$5$0$1$0(coroutineScope, payChangeRequestViewModel, twoLayerCCCBottomSheetScaffoldState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LaborHoursPickerViewKt.LaborHoursPickerView(laborHoursVM, function0, (Function0) objRememberedValue2, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1957514126);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PayChangeRequestView_AjpBEmI$lambda$5$0$0$0(CoroutineScope coroutineScope, PayChangeRequestViewModel payChangeRequestViewModel, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PayChangeRequestViewKt$PayChangeRequestView$3$1$1$1$1(payChangeRequestViewModel, twoLayerCCCBottomSheetScaffoldState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PayChangeRequestView_AjpBEmI$lambda$5$0$1$0(CoroutineScope coroutineScope, PayChangeRequestViewModel payChangeRequestViewModel, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PayChangeRequestViewKt$PayChangeRequestView$3$1$2$1$1(payChangeRequestViewModel, twoLayerCCCBottomSheetScaffoldState, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit PayChangeRequestView_AjpBEmI$lambda$6(TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, CoroutineScope coroutineScope, PayChangeRequestViewModel payChangeRequestViewModel, PayChangeRequestDelegate payChangeRequestDelegate, Context context, FocusManager focusManager, LoadingViewController loadingViewController, PaddingValues unused$var$, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
        ComposerKt.sourceInformation(composer, "C148@7034L195:PayChangeRequestView.kt#waqws");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1693947545, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestView.<anonymous> (PayChangeRequestView.kt:148)");
            }
            PayChangeRequestContent(twoLayerCCCBottomSheetScaffoldState, coroutineScope, payChangeRequestViewModel, payChangeRequestDelegate, context, focusManager, loadingViewController, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void PayChangeRequestContent(final TwoLayerCCCBottomSheetScaffoldState scaffoldState, CoroutineScope coroutineScope, PayChangeRequestViewModel payChangeRequestViewModel, final PayChangeRequestDelegate payChangeRequestDelegate, final Context context, final FocusManager focusManager, final LoadingViewController loadingView, Composer composer, final int i) {
        int i2;
        final CoroutineScope scope = coroutineScope;
        final PayChangeRequestViewModel vm = payChangeRequestViewModel;
        PayChangeRequestDelegate payChangeRequestDelegate2 = payChangeRequestDelegate;
        Context context2 = context;
        FocusManager focusManager2 = focusManager;
        Intrinsics.checkNotNullParameter(scaffoldState, "scaffoldState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(focusManager2, "focusManager");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Composer composerStartRestartGroup = composer.startRestartGroup(-137301285);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayChangeRequestContent)N(scaffoldState,scope,vm,changeDelegate,context,focusManager,loadingView)171@7620L16,172@7693L16,173@7753L7,181@7917L2362:PayChangeRequestView.kt#waqws");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(scaffoldState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(scope) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(vm) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(payChangeRequestDelegate2) : composerStartRestartGroup.changedInstance(payChangeRequestDelegate2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(context2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(focusManager2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(loadingView) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-137301285, i3, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestContent (PayChangeRequestView.kt:170)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getRequestFieldsFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.isSubmitButtonEnabledFlow(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            Modifier modifierComposed$default = ComposedModifierKt.composed$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$PayChangeRequestContent$$inlined$imePadding$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer2, Integer num) {
                    return invoke(modifier, composer2, num.intValue());
                }

                public final Modifier invoke(Modifier composed, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(composed, "$this$composed");
                    composer2.startReplaceableGroup(637062173);
                    ProvidableCompositionLocal<WindowInsets> localWindowInsets = WindowInsetsKt.getLocalWindowInsets();
                    ComposerKt.sourceInformationMarkerStart(composer2, 103361330, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composer2.consume(localWindowInsets);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierPadding = PaddingKt.padding(composed, com.google.accompanist.insets.PaddingKt.m11569rememberInsetsPaddingValuess2pLCVw(((WindowInsets) objConsume2).getIme(), true, false, true, true, 0.0f, 0.0f, 0.0f, 0.0f, composer2, 27696, 484));
                    composer2.endReplaceableGroup();
                    return modifierPadding;
                }
            }, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierComposed$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1714931508, "C190@8168L21,186@8019L757,211@8786L1487:PayChangeRequestView.kt#waqws");
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(32.0f), 0.0f, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(27.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1377392932, "C193@8278L30,207@8642L30,208@8750L14,208@8685L81:PayChangeRequestView.kt#waqws");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1152812130);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*196@8366L248");
            Iterator<T> it = PayChangeRequestContent$lambda$0(stateCollectAsState).iterator();
            while (it.hasNext()) {
                int i4 = i3 << 3;
                PayChangeRequestViewModel payChangeRequestViewModel2 = vm;
                FieldViewContent((PayChangeRequestFieldVM) it.next(), payChangeRequestViewModel2, payChangeRequestDelegate2, coroutineScope, scaffoldState, context2, focusManager2, composerStartRestartGroup, ((i3 >> 3) & 1008) | ((i3 << 6) & 7168) | ((i3 << 12) & 57344) | (458752 & i4) | (i4 & 3670016));
                payChangeRequestDelegate2 = payChangeRequestDelegate;
                context2 = context;
                focusManager2 = focusManager;
                vm = payChangeRequestViewModel2;
            }
            scope = coroutineScope;
            composerStartRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), composerStartRestartGroup, 6);
            SpacerKt.Spacer(WindowInsetsSizeKt.windowInsetsBottomHeight(Modifier.INSTANCE, WindowInsets_androidKt.getNavigationBars(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composerStartRestartGroup, 6)), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0.0f, Dp.m9424constructorimpl(20.0f), 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 495114790, "C236@9749L248,218@9034L473,217@9000L1168,247@10247L14,247@10182L81:PayChangeRequestView.kt#waqws");
            Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(32.0f), 0.0f, 2, null);
            boolean zPayChangeRequestContent$lambda$1 = PayChangeRequestContent$lambda$1(stateCollectAsState2);
            ButtonColors buttonColorsM2952buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2952buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), Color.INSTANCE.m6624getWhite0d7_KjU(), androidx.compose.ui.graphics.ColorKt.Color(4292796126L), ColorKt.getLightGrey(), composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 3510, 0);
            RoundedCornerShape roundedCornerShapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(0.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 293066407, "CC(remember):PayChangeRequestView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(scope) | composerStartRestartGroup.changedInstance(loadingView) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(navHostController);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PayChangeRequestViewKt.PayChangeRequestContent$lambda$2$1$0$0(scope, loadingView, vm, navHostController);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue, modifierM2046paddingVpY3zN4$default2, zPayChangeRequestContent$lambda$1, null, null, roundedCornerShapeM2352RoundedCornerShape0680j_4, null, buttonColorsM2952buttonColorsro_MJ88, null, ComposableSingletons$PayChangeRequestViewKt.INSTANCE.m11136getLambda$680861122$androidApp(), composerStartRestartGroup, 805306416, 344);
            SpacerKt.Spacer(WindowInsetsSizeKt.windowInsetsBottomHeight(Modifier.INSTANCE, WindowInsets_androidKt.getNavigationBars(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composerStartRestartGroup, 6)), composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestViewKt.PayChangeRequestContent$lambda$3(scaffoldState, scope, vm, payChangeRequestDelegate, context, focusManager, loadingView, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PayChangeRequestContent$onError(LoadingViewController loadingViewController, PayChangeRequestViewModel payChangeRequestViewModel, Throwable th) {
        LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        payChangeRequestViewModel.trackCreatePayRequestError();
        payChangeRequestViewModel.getAppDialog().displayError(th, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PayChangeRequestContent$lambda$2$1$0$0(CoroutineScope coroutineScope, LoadingViewController loadingViewController, PayChangeRequestViewModel payChangeRequestViewModel, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1(loadingViewController, payChangeRequestViewModel, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void FieldViewContent(final PayChangeRequestFieldVM fieldVM, final PayChangeRequestViewModel vm, final PayChangeRequestDelegate payChangeRequestDelegate, final CoroutineScope scope, final TwoLayerCCCBottomSheetScaffoldState scaffoldState, final Context context, final FocusManager focusManager, Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        Intrinsics.checkNotNullParameter(fieldVM, "fieldVM");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(scaffoldState, "scaffoldState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(focusManager, "focusManager");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1919534512);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FieldViewContent)N(fieldVM,vm,changeDelegate,scope,scaffoldState,context,focusManager)263@10651L7:PayChangeRequestView.kt#waqws");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(fieldVM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(vm) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(payChangeRequestDelegate) : composerStartRestartGroup.changedInstance(payChangeRequestDelegate) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(scope) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(scaffoldState) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(context) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(focusManager) ? 1048576 : 524288;
        }
        if (!composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1919534512, i2, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.FieldViewContent (PayChangeRequestView.kt:262)");
            }
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume;
            if (fieldVM.getType() == PayChangeRequestFieldType.REQUEST_TYPE) {
                composerStartRestartGroup.startReplaceGroup(-1657668301);
                ComposerKt.sourceInformation(composerStartRestartGroup, "266@10786L347,266@10734L399");
                PayChangeRequestDropDownFieldVM requestTypeFieldVM = vm.getRequestTypeFieldVM();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2131681237, "CC(remember):PayChangeRequestView.kt#9igjgp");
                boolean zChangedInstance = ((i2 & 896) == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(payChangeRequestDelegate))) | composerStartRestartGroup.changedInstance(vm);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.FieldViewContent$lambda$0$0(vm, payChangeRequestDelegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i3 = 0;
                PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView(requestTypeFieldVM, (Function0) objRememberedValue, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i3 = 0;
                composerStartRestartGroup.startReplaceGroup(-1657269486);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.MISSING_RO) {
                composerStartRestartGroup.startReplaceGroup(-1657195241);
                ComposerKt.sourceInformation(composerStartRestartGroup, "282@11345L199,279@11213L331");
                Modifier.Companion companion = Modifier.INSTANCE;
                int i7 = i2;
                FormFieldPropertyViewModel<RepairOrderDetails> roFieldVM = vm.getRoFieldVM();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2131663497, "CC(remember):PayChangeRequestView.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(vm);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PayChangeRequestViewKt.FieldViewContent$lambda$1$0(vm, (RepairOrderDetails) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i4 = i7;
                str = "CC(remember):PayChangeRequestView.kt#9igjgp";
                i5 = 0;
                FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView(companion, roFieldVM, function1, composerStartRestartGroup, 6, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i4 = i2;
                i5 = i3;
                str = "CC(remember):PayChangeRequestView.kt#9igjgp";
                composerStartRestartGroup.startReplaceGroup(-1656861774);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.LABOR_TYPE) {
                composerStartRestartGroup.startReplaceGroup(-1656779252);
                ComposerKt.sourceInformation(composerStartRestartGroup, "291@11674L548,291@11624L598");
                PayChangeRequestLaborTypeViewModel laborTypeFieldVM = vm.getLaborTypeFieldVM();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2131652620, str);
                int i8 = (composerStartRestartGroup.changedInstance(vm) ? 1 : 0) | (((i4 & 896) == 256 || ((i4 & 512) != 0 && composerStartRestartGroup.changedInstance(payChangeRequestDelegate))) ? 1 : i5) | (composerStartRestartGroup.changedInstance(applicationDialog) ? 1 : 0);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (i8 != 0 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.FieldViewContent$lambda$2$0(vm, payChangeRequestDelegate, applicationDialog);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView(laborTypeFieldVM, (Function0) objRememberedValue3, composerStartRestartGroup, i5, i5);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1656189198);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.ASSIGNED_HOURS) {
                composerStartRestartGroup.startReplaceGroup(-1656108660);
                ComposerKt.sourceInformation(composerStartRestartGroup, "311@12423L289,308@12306L406");
                PayChangeRequestHoursFieldVM assignedHoursFieldVM = vm.getAssignedHoursFieldVM();
                LaborHoursViewModel laborHoursVM = vm.getAssignedHoursFieldVM().getLaborHoursVM();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2131628911, str);
                int i9 = (composerStartRestartGroup.changedInstance(vm) ? 1 : 0) | (composerStartRestartGroup.changedInstance(context) ? 1 : 0) | (composerStartRestartGroup.changedInstance(focusManager) ? 1 : 0) | (composerStartRestartGroup.changedInstance(scope) ? 1 : 0) | ((i4 & 57344) == 16384 ? 1 : i5);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (i9 != 0 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.FieldViewContent$lambda$3$0(vm, context, focusManager, scope, scaffoldState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                    objRememberedValue4 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PayChangeRequestHoursFieldViewKt.HoursFieldView(assignedHoursFieldVM, laborHoursVM, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1655703118);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.UNPAID_HOURS) {
                composerStartRestartGroup.startReplaceGroup(-1655624750);
                ComposerKt.sourceInformation(composerStartRestartGroup, "326@12907L287,323@12794L400");
                PayChangeRequestHoursFieldVM unpaidHoursFieldVM = vm.getUnpaidHoursFieldVM();
                LaborHoursViewModel laborHoursVM2 = vm.getUnpaidHoursFieldVM().getLaborHoursVM();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2131613425, str);
                int i10 = (composerStartRestartGroup.changedInstance(vm) ? 1 : 0) | (composerStartRestartGroup.changedInstance(context) ? 1 : 0) | (composerStartRestartGroup.changedInstance(focusManager) ? 1 : 0) | (composerStartRestartGroup.changedInstance(scope) ? 1 : 0) | ((i4 & 57344) == 16384 ? 1 : i5);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (i10 != 0 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.FieldViewContent$lambda$4$0(vm, context, focusManager, scope, scaffoldState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj2);
                    objRememberedValue5 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PayChangeRequestHoursFieldViewKt.HoursFieldView(unpaidHoursFieldVM, laborHoursVM2, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1655224974);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.AMOUNT) {
                composerStartRestartGroup.startReplaceGroup(-1655163439);
                ComposerKt.sourceInformation(composerStartRestartGroup, "338@13270L49");
                i6 = 1;
                PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView(null, vm.getAmountFieldVM(), composerStartRestartGroup, i5, 1);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i6 = 1;
                composerStartRestartGroup.startReplaceGroup(-1655100974);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.HOURS) {
                composerStartRestartGroup.startReplaceGroup(-1655030108);
                ComposerKt.sourceInformation(composerStartRestartGroup, "345@13495L281,342@13394L382");
                int i11 = i6;
                PayChangeRequestHoursFieldVM hoursFieldVM = vm.getHoursFieldVM();
                LaborHoursViewModel laborHoursVM3 = vm.getHoursFieldVM().getLaborHoursVM();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2131594615, str);
                int i12 = (composerStartRestartGroup.changedInstance(vm) ? 1 : 0) | (composerStartRestartGroup.changedInstance(context) ? 1 : 0) | (composerStartRestartGroup.changedInstance(focusManager) ? 1 : 0) | (composerStartRestartGroup.changedInstance(scope) ? 1 : 0) | ((i4 & 57344) == 16384 ? i11 : i5);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (i12 != 0 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PayChangeRequestViewKt.FieldViewContent$lambda$5$0(vm, context, focusManager, scope, scaffoldState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PayChangeRequestHoursFieldViewKt.HoursFieldView(hoursFieldVM, laborHoursVM3, (Function0) objRememberedValue6, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1654647630);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (fieldVM.getType() == PayChangeRequestFieldType.COMMENT) {
                composerStartRestartGroup.startReplaceGroup(-1654583491);
                ComposerKt.sourceInformation(composerStartRestartGroup, "357@13853L101");
                MultilineTextBox(vm.getCommentsFieldVM(), "Comments", composerStartRestartGroup, 48);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1654471054);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return PayChangeRequestViewKt.FieldViewContent$lambda$6(fieldVM, vm, payChangeRequestDelegate, scope, scaffoldState, context, focusManager, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldViewContent$lambda$0$0(PayChangeRequestViewModel payChangeRequestViewModel, PayChangeRequestDelegate payChangeRequestDelegate) {
        String display;
        payChangeRequestViewModel.resetFieldsFocus();
        payChangeRequestViewModel.getRequestTypeFieldVM().setFocused(true);
        if (payChangeRequestDelegate != null) {
            List<BottomSheetPickerItem> types = payChangeRequestViewModel.getTypes();
            int i = R.string.request_type;
            BottomSheetPickerItem selectedItem = payChangeRequestViewModel.getRequestTypeFieldVM().getSelectedItem();
            if (selectedItem == null || (display = selectedItem.getDisplay()) == null) {
                display = "";
            }
            payChangeRequestDelegate.onRequestTypeClicked(types, i, display, PayChangeRequestFieldType.REQUEST_TYPE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldViewContent$lambda$1$0(PayChangeRequestViewModel payChangeRequestViewModel, RepairOrderDetails repairOrderDetails) {
        payChangeRequestViewModel.resetFieldsFocus();
        if (repairOrderDetails != null) {
            payChangeRequestViewModel.getRoFieldVM().onValueChanged(repairOrderDetails, repairOrderDetails.getRoNumber());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldViewContent$lambda$2$0(PayChangeRequestViewModel payChangeRequestViewModel, PayChangeRequestDelegate payChangeRequestDelegate, ApplicationDialog applicationDialog) {
        String display;
        payChangeRequestViewModel.resetFieldsFocus();
        payChangeRequestViewModel.getLaborTypeFieldVM().setFocused(true);
        if (payChangeRequestDelegate != null) {
            List<BottomSheetPickerItem> pickerItems = payChangeRequestViewModel.getLaborTypeFieldVM().getPickerItems();
            int i = R.string.labor_type;
            BottomSheetPickerItem selectedItem = payChangeRequestViewModel.getLaborTypeFieldVM().getSelectedItem();
            if (selectedItem == null || (display = selectedItem.getDisplay()) == null) {
                display = "";
            }
            payChangeRequestDelegate.onLaborTypeClicked(pickerItems, i, display, PayChangeRequestFieldType.LABOR_TYPE);
        }
        if (payChangeRequestViewModel.getLaborTypeFieldVM().getPickerItems().isEmpty()) {
            applicationDialog.displayAlertBar("Please try to logout and log back in", "Unable to load labor types");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldViewContent$lambda$3$0(PayChangeRequestViewModel payChangeRequestViewModel, Context context, FocusManager focusManager, CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState) {
        payChangeRequestViewModel.resetFieldsFocus();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hide((Activity) context);
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        payChangeRequestViewModel.getAssignedHoursFieldVM().setFocused(true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PayChangeRequestViewKt$FieldViewContent$4$1$1(twoLayerCCCBottomSheetScaffoldState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldViewContent$lambda$4$0(PayChangeRequestViewModel payChangeRequestViewModel, Context context, FocusManager focusManager, CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState) {
        payChangeRequestViewModel.resetFieldsFocus();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hide((Activity) context);
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        payChangeRequestViewModel.getUnpaidHoursFieldVM().setFocused(true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PayChangeRequestViewKt$FieldViewContent$5$1$1(twoLayerCCCBottomSheetScaffoldState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldViewContent$lambda$5$0(PayChangeRequestViewModel payChangeRequestViewModel, Context context, FocusManager focusManager, CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState) {
        payChangeRequestViewModel.resetFieldsFocus();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hide((Activity) context);
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        payChangeRequestViewModel.getHoursFieldVM().setFocused(true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PayChangeRequestViewKt$FieldViewContent$6$1$1(twoLayerCCCBottomSheetScaffoldState, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void MultilineTextBox(final PayChangeRequestCommentsVM vm, final String placeholder, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Composer composerStartRestartGroup = composer.startRestartGroup(92265512);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MultilineTextBox)N(vm,placeholder)371@14224L16,372@14269L16,374@14374L1473,374@14291L1556:PayChangeRequestView.kt#waqws");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(placeholder) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(92265512, i2, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MultilineTextBox (PayChangeRequestView.kt:365)");
            }
            TextSelectionColors textSelectionColors = new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getTextFlow(), null, composerStartRestartGroup, 0, 1);
            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(textSelectionColors), ComposableLambdaKt.rememberComposableLambda(2082734312, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestViewKt.MultilineTextBox$lambda$2(vm, stateCollectAsState2, placeholder, stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestViewKt.MultilineTextBox$lambda$3(vm, placeholder, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MultilineTextBox$lambda$2(final PayChangeRequestCommentsVM payChangeRequestCommentsVM, State state, final String str, final State state2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C375@14384L1457:PayChangeRequestView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2082734312, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MultilineTextBox.<anonymous> (PayChangeRequestView.kt:375)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 985897335, "C384@14739L66,404@15576L241,378@14525L68,387@14837L376,376@14441L1390:PayChangeRequestView.kt#waqws");
            String strMultilineTextBox$lambda$1 = MultilineTextBox$lambda$1(state);
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(120.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 308906016, "CC(remember):PayChangeRequestView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(payChangeRequestCommentsVM);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PayChangeRequestViewKt.MultilineTextBox$lambda$2$0$0$0(payChangeRequestCommentsVM, (FocusState) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierM2076height3ABfNKs, (Function1) objRememberedValue);
            TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
            RoundedCornerShape roundedCornerShapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(2.0f));
            float fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
            float fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            TextFieldColors textFieldColorsM3221outlinedTextFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m3221outlinedTextFieldColorsdx8h9Zs(0L, 0L, 0L, ColorKt.getPrimaryBlue(), 0L, ColorKt.getPrimaryBlue(), Color.m6586copywmQWz5c$default(ColorKt.getLightText(), payChangeRequestCommentsVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 199680, 0, 48, 2097047);
            ComposerKt.sourceInformationMarkerStart(composer, 308899170, "CC(remember):PayChangeRequestView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(payChangeRequestCommentsVM);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PayChangeRequestViewKt.MultilineTextBox$lambda$2$0$1$0(payChangeRequestCommentsVM, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCCommentsTextFieldKt.m10649CCCCommentsTextFieldNkOUn2c(strMultilineTextBox$lambda$1, (Function1) objRememberedValue2, modifierOnFocusChanged, false, false, textStyle, null, ComposableLambdaKt.rememberComposableLambda(-677689816, true, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeRequestViewKt.MultilineTextBox$lambda$2$0$2(payChangeRequestCommentsVM, str, state2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), null, null, false, null, keyboardOptionsM2431copyINvB4aQ$default, null, false, 5, 0, fM9424constructorimpl2, fM9424constructorimpl, null, roundedCornerShapeM2352RoundedCornerShape0680j_4, textFieldColorsM3221outlinedTextFieldColorsdx8h9Zs, composer, 12779520, 113442816, 0, 618328);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultilineTextBox$lambda$2$0$1$0(PayChangeRequestCommentsVM payChangeRequestCommentsVM, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        payChangeRequestCommentsVM.setText(newText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultilineTextBox$lambda$2$0$0$0(PayChangeRequestCommentsVM payChangeRequestCommentsVM, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        payChangeRequestCommentsVM.updateFocus(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultilineTextBox$lambda$2$0$2(PayChangeRequestCommentsVM payChangeRequestCommentsVM, String str, State state, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "C388@14859L336:PayChangeRequestView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-677689816, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.MultilineTextBox.<anonymous>.<anonymous>.<anonymous> (PayChangeRequestView.kt:388)");
            }
            long sp = TextUnitKt.getSp(15);
            if (MultilineTextBox$lambda$0(state)) {
                jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
            } else {
                jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), payChangeRequestCommentsVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            TextKt.m3238Text4IGK_g(str, (Modifier) null, jM6586copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean PayChangeRequestView_AjpBEmI$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean PayChangeRequestView_AjpBEmI$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean PayChangeRequestView_AjpBEmI$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final List<PayChangeRequestFieldVM> PayChangeRequestContent$lambda$0(State<? extends List<? extends PayChangeRequestFieldVM>> state) {
        return (List) state.getValue();
    }

    private static final boolean PayChangeRequestContent$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean MultilineTextBox$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final String MultilineTextBox$lambda$1(State<String> state) {
        return state.getValue();
    }
}
