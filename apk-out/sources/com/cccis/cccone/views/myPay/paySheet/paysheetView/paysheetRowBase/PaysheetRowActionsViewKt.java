package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivityKt;
import com.cccis.cccone.views.myPay.paySheet.PaysheetContext;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.PayRequestRowViewModel;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PaysheetRowActionsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a+\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"PaysheetRowActionsView", "", "model", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetRowViewModelBase;", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetRowViewModelBase;Landroidx/compose/runtime/Composer;I)V", "ActionControl", "text1", "", "text2", "action", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetRowActionsViewKt {
    static final Unit ActionControl$lambda$2(String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        ActionControl(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaysheetRowActionsView$lambda$2(PaysheetRowViewModelBase paysheetRowViewModelBase, int i, Composer composer, int i2) {
        PaysheetRowActionsView(paysheetRowViewModelBase, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PaysheetRowActionsView(final PaysheetRowViewModelBase paysheetRowViewModelBase, Composer composer, final int i) {
        int i2;
        final PaysheetRowViewModelBase model = paysheetRowViewModelBase;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1080128388);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaysheetRowActionsView)N(model)45@2317L7,46@2368L7,47@2423L7,49@2546L24,52@2627L71,52@2604L94,108@4480L3304:PaysheetRowActionsView.kt#muza6i");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1080128388, i2, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsView (PaysheetRowActionsView.kt:44)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume2;
            ProvidableCompositionLocal<PaysheetContext> localPaysheetContext = PaysheetActivityKt.getLocalPaysheetContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localPaysheetContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PaysheetContext paysheetContext = (PaysheetContext) objConsume3;
            LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            final LoadingViewController loadingViewControllerCreate = companion.create((Activity) context, "Please wait...");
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
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1378717923, "CC(remember):PaysheetRowActionsView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$0$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 6);
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getPrimaryBlue(), null, 2, null), Dp.m9424constructorimpl(92.0f));
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -927451955, "C:PaysheetRowActionsView.kt#muza6i");
            if (model instanceof PaysheetFlatRateRowViewModel) {
                composerStartRestartGroup.startReplaceGroup(-927428024);
                ComposerKt.sourceInformation(composerStartRestartGroup, "117@4756L458,129@5232L168,135@5418L404");
                ActionControl("View", "Pay History", new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$1$0(booleanRef, paysheetContext, model, navHostController, loadingViewControllerCreate, coroutineScope);
                    }
                }, composerStartRestartGroup, 54);
                SpacerKt.Spacer(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f)), 0.8f), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), composerStartRestartGroup, 6);
                ActionControl("View", "Assignment", new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$1$1(booleanRef, paysheetContext, paysheetRowViewModelBase, loadingViewControllerCreate, coroutineScope);
                    }
                }, composerStartRestartGroup, 54);
                if (paysheetRowViewModelBase.getIsPayRequestEnabled()) {
                    composerStartRestartGroup.startReplaceGroup(-926339645);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "147@5893L184,153@6099L497");
                    SpacerKt.Spacer(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f)), 0.8f), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), composerStartRestartGroup, 6);
                    model = paysheetRowViewModelBase;
                    ActionControl(EventNames.Categories.EVENT_CATEGORY_PAY, "Adjustment", new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$1$2(booleanRef, paysheetRowViewModelBase, paysheetContext, loadingViewControllerCreate, coroutineScope);
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    model = paysheetRowViewModelBase;
                    composerStartRestartGroup.startReplaceGroup(-925625622);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else if (model instanceof PaysheetHourlyRowViewModel) {
                composerStartRestartGroup.startReplaceGroup(-925551005);
                ComposerKt.sourceInformation(composerStartRestartGroup, "169@6693L423");
                ActionControl("View", "Timecard", new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$1$3(booleanRef, paysheetContext, model, navHostController, loadingViewControllerCreate, coroutineScope);
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            } else if (model instanceof PayRequestRowViewModel) {
                composerStartRestartGroup.startReplaceGroup(-925052649);
                ComposerKt.sourceInformation(composerStartRestartGroup, "182@7191L563");
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$1$4(booleanRef, model, paysheetContext, navHostController, loadingViewControllerCreate, coroutineScope);
                    }
                };
                model = model;
                ActionControl("View", "Pay History", function0, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-924470934);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetRowActionsViewKt.PaysheetRowActionsView$lambda$2(model, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static /* synthetic */ void PaysheetRowActionsView$onNextAction$default(LoadingViewController loadingViewController, Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, PaysheetRowViewModelBase paysheetRowViewModelBase, String str, String str2, String str3, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        PaysheetRowActionsView$onNextAction(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, str, str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? true : z, (i & 256) != 0 ? true : z2, function1);
    }

    private static final void PaysheetRowActionsView$onNextAction(LoadingViewController loadingViewController, Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, PaysheetRowViewModelBase paysheetRowViewModelBase, String str, String str2, String str3, boolean z, boolean z2, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        if (z2) {
            loadingViewController.show();
        }
        booleanRef.element = true;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1(function1, loadingViewController, paysheetRowViewModelBase, str2, str3, str, booleanRef, z, coroutineScope, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetRowActionsView$lambda$1$0(Ref.BooleanRef booleanRef, PaysheetContext paysheetContext, PaysheetRowViewModelBase paysheetRowViewModelBase, NavHostController navHostController, LoadingViewController loadingViewController, CoroutineScope coroutineScope) {
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, "Failed to download pay history", EventNames.EVENT_NAME_PAYHISTORY_LOADERROR, null, false, false, new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$1$1(paysheetContext, paysheetRowViewModelBase, navHostController, null), 448, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetRowActionsView$lambda$1$1(Ref.BooleanRef booleanRef, PaysheetContext paysheetContext, PaysheetRowViewModelBase paysheetRowViewModelBase, LoadingViewController loadingViewController, CoroutineScope coroutineScope) {
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, "Failed to download assignment information", EventNames.EVENT_NAME_PAYASSIGNMENT_LOADERROR, null, false, false, new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1(paysheetContext, paysheetRowViewModelBase, null), 448, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetRowActionsView$lambda$1$2(Ref.BooleanRef booleanRef, PaysheetRowViewModelBase paysheetRowViewModelBase, PaysheetContext paysheetContext, LoadingViewController loadingViewController, CoroutineScope coroutineScope) {
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, "Failed to load change request", null, null, false, false, new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1(paysheetRowViewModelBase, paysheetContext, null), 192, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetRowActionsView$lambda$1$3(Ref.BooleanRef booleanRef, PaysheetContext paysheetContext, PaysheetRowViewModelBase paysheetRowViewModelBase, NavHostController navHostController, LoadingViewController loadingViewController, CoroutineScope coroutineScope) {
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, "Failed to download time card", EventNames.EVENT_NAME_PAYTIMECARD_LOADERROR, null, false, false, new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$4$1(paysheetContext, paysheetRowViewModelBase, navHostController, null), 448, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetRowActionsView$lambda$1$4(Ref.BooleanRef booleanRef, PaysheetRowViewModelBase paysheetRowViewModelBase, PaysheetContext paysheetContext, NavHostController navHostController, LoadingViewController loadingViewController, CoroutineScope coroutineScope) {
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, "Failed to download pay history", EventNames.EVENT_NAME_PAYREQUEST_HISTORYERROR, ((PayRequestRowViewModel) paysheetRowViewModelBase).getPaysheetType().toAnalyticLabel(), false, false, new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1(paysheetRowViewModelBase, paysheetContext, navHostController, null), 384, null);
        return Unit.INSTANCE;
    }

    private static final void ActionControl(final String str, String str2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final String str3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-348601888);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ActionControl)N(text1,text2,action)205@8042L47,201@7882L537:PaysheetRowActionsView.kt#muza6i");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            str3 = str2;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-348601888, i2, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.ActionControl (PaysheetRowActionsView.kt:200)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042255, "CC(remember):PaysheetRowActionsView.kt#9igjgp");
            boolean z = (i2 & 896) == 256;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetRowActionsViewKt.ActionControl$lambda$0$0(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2046paddingVpY3zN4$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1241808134, "C209@8106L149,215@8264L149:PaysheetRowActionsView.kt#muza6i");
            composer2 = composerStartRestartGroup;
            TextKt.m3238Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m6624getWhite0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i2 & 14) | 200064, 0, 131026);
            str3 = str2;
            TextKt.m3238Text4IGK_g(str3, (Modifier) null, Color.INSTANCE.m6624getWhite0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i2 >> 3) & 14) | 200064, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetRowActionsViewKt.ActionControl$lambda$2(str, str3, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionControl$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult PaysheetRowActionsView$lambda$0$0(final LoadingViewController loadingViewController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$lambda$0$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                loadingViewController.dispose();
            }
        };
    }
}
