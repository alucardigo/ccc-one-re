package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavHostController;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.app.ui.compose.ComposeRememberingKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TLValuationRequestView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"TLValuationRequestView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestViewKt {
    static final Unit TLValuationRequestView$lambda$5(TLValuationRequestViewModel tLValuationRequestViewModel, int i, Composer composer, int i2) {
        TLValuationRequestView(tLValuationRequestViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationRequestView(final TLValuationRequestViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2057568482);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationRequestView)N(viewModel)52@2829L7,53@2880L7,54@2921L16,55@2973L7,56@3022L105,56@3003L124,59@3174L16,61@3234L94,61@3196L132,69@3397L303,79@3707L4391,67@3334L4764:TLValuationRequestView.kt#jgilq6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2057568482, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestView (TLValuationRequestView.kt:51)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume2;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1638345561, "CC(remember):TLValuationRequestView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRequestViewKt.TLValuationRequestView$lambda$1$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LoadingViewController loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue, composerStartRestartGroup, 0);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.isRefreshing(), null, composerStartRestartGroup, 0, 1);
            StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1638338788, "CC(remember):TLValuationRequestView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
            TLValuationRequestViewKt$TLValuationRequestView$1$1 tLValuationRequestViewKt$TLValuationRequestView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || tLValuationRequestViewKt$TLValuationRequestView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationRequestViewKt$TLValuationRequestView$1$1RememberedValue = new TLValuationRequestViewKt$TLValuationRequestView$1$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(tLValuationRequestViewKt$TLValuationRequestView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) tLValuationRequestViewKt$TLValuationRequestView$1$1RememberedValue, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1962635814, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestViewKt.TLValuationRequestView$lambda$3(navHostController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, ColorKt.getPrimaryBg(), 0L, null, ComposableLambdaKt.rememberComposableLambda(979122863, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationRequestViewKt.TLValuationRequestView$lambda$4(stateCollectAsState2, viewModel, applicationDialog, stateCollectAsState, loadingViewController, context, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 445);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestViewKt.TLValuationRequestView$lambda$5(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController TLValuationRequestView$lambda$1$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return LoadingViewController.Companion.create$default(companion, (Activity) context, TLValuationRequestViewModel.INSTANCE.getSubmitPromptTitle(), TLValuationRequestViewModel.INSTANCE.getSubmitPromptMessage(), false, 8, null);
    }

    static final Unit TLValuationRequestView$lambda$3(final NavHostController navHostController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3626L64,70@3411L279:TLValuationRequestView.kt#jgilq6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962635814, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestView.<anonymous> (TLValuationRequestView.kt:70)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -602366918, "CC(remember):TLValuationRequestView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRequestViewKt.TLValuationRequestView$lambda$3$0$0(navHostController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Valuation Request", false, true, true, false, true, 0.0f, null, (Function0) objRememberedValue, composer, 200070, 210);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestView$lambda$3$0$0(NavHostController navHostController) {
        LocalNavControllerKt.popStackOrFinish(navHostController);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRequestView$lambda$4(State state, final TLValuationRequestViewModel tLValuationRequestViewModel, final ApplicationDialog applicationDialog, final State state2, final LoadingViewController loadingViewController, final Context context, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)82@3815L430,93@4247L3845,80@3728L4364:TLValuationRequestView.kt#jgilq6");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(979122863, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestView.<anonymous> (TLValuationRequestView.kt:80)");
            }
            boolean zBooleanValue = ((Boolean) state.getValue()).booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, 339237405, "CC(remember):TLValuationRequestView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationRequestViewModel) | composer.changedInstance(applicationDialog);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRequestViewKt.TLValuationRequestView$lambda$4$0$0(tLValuationRequestViewModel, applicationDialog);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCPullToRefreshViewKt.CCCPullToRefreshView(zBooleanValue, padding, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1103790157, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationRequestViewKt.TLValuationRequestView$lambda$4$1(padding, tLValuationRequestViewModel, state2, loadingViewController, context, applicationDialog, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, ((i2 << 3) & 112) | 3072);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestView$lambda$4$0$0(TLValuationRequestViewModel tLValuationRequestViewModel, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRequestViewModel), null, null, new TLValuationRequestViewKt$TLValuationRequestView$3$1$1$1(tLValuationRequestViewModel, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestView$lambda$4$1(PaddingValues paddingValues, final TLValuationRequestViewModel tLValuationRequestViewModel, State state, final LoadingViewController loadingViewController, final Context context, final ApplicationDialog applicationDialog, BoxScope CCCPullToRefreshView, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CCCPullToRefreshView, "$this$CCCPullToRefreshView");
        ComposerKt.sourceInformation(composer2, "C94@4261L3821:TLValuationRequestView.kt#jgilq6");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1103790157, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestView.<anonymous>.<anonymous> (TLValuationRequestView.kt:94)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1178522350, "C102@4554L21,99@4412L486:TLValuationRequestView.kt#jgilq6");
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(ScrollKt.verticalScroll$default(WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, paddingValues), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), 0.0f, Dp.m9424constructorimpl(Dp.m9424constructorimpl(20.0f) + paddingValues.getTop()), 0.0f, Dp.m9424constructorimpl(20.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM2048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -693768925, "C105@4711L43,106@4775L41,107@4837L43:TLValuationRequestView.kt#jgilq6");
            TLValuationRequestStatusCardViewKt.TLValuationRequestStatusCardView(tLValuationRequestViewModel, composer2, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composer2, 6);
            TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView(tLValuationRequestViewModel, composer2, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (TLValuationRequestView$lambda$0(state).isSubmitButtonVisible()) {
                composer2.startReplaceGroup(1179038406);
                ComposerKt.sourceInformation(composer2, "111@4971L41,113@5034L3016");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(60.0f)), composer2, 6);
                Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), Dp.m9424constructorimpl(30.0f), 0.0f, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(30.0f), 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM2048paddingqDBjuR0$default2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -496493371, "C161@7619L182,119@5320L1982,118@5274L2754:TLValuationRequestView.kt#jgilq6");
                boolean zIsSubmitButtonEnabled = TLValuationRequestView$lambda$0(state).isSubmitButtonEnabled();
                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f));
                ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), 0L, ColorKt.getDisabledPrimaryBlue(), 0L, composer, (ButtonDefaults.$stable << 12) | 390, 10);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 1369458106, "CC(remember):TLValuationRequestView.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(tLValuationRequestViewModel) | composer2.changedInstance(loadingViewController) | composer2.changedInstance(context) | composer2.changedInstance(applicationDialog);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationRequestViewKt.TLValuationRequestView$lambda$4$1$0$1$0$0(tLValuationRequestViewModel, loadingViewController, context, applicationDialog);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.Button((Function0) objRememberedValue, modifierM2076height3ABfNKs, zIsSubmitButtonEnabled, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$TLValuationRequestViewKt.INSTANCE.getLambda$1885829644$androidApp(), composer2, 805309488, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1182035765);
                composer2.endReplaceGroup();
            }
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestView$lambda$4$1$0$1$0$0(TLValuationRequestViewModel tLValuationRequestViewModel, LoadingViewController loadingViewController, Context context, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRequestViewModel), null, null, new TLValuationRequestViewKt$TLValuationRequestView$3$2$1$2$1$1$1(tLValuationRequestViewModel, loadingViewController, context, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final TLValuationRequestModel TLValuationRequestView$lambda$0(State<TLValuationRequestModel> state) {
        return state.getValue();
    }
}
