package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.FabPosition;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCFloatingActionButtonKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel;
import com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TLValuationRefurbishmentsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"TLValuationRefurbishmentsView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentsViewKt {
    static final Unit TLValuationRefurbishmentsView$lambda$6(TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, int i, Composer composer, int i2) {
        TLValuationRefurbishmentsView(tLValuationRefurbishmentsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationRefurbishmentsView(final TLValuationRefurbishmentsViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1430690288);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationRefurbishmentsView)N(viewModel)48@2350L52,49@2425L21,50@2490L7,51@2539L7,52@2578L7,53@2611L24,56@2715L249,56@2677L287,68@3040L174,93@3952L363,76@3344L589,104@4318L1784,66@2970L3132:TLValuationRefurbishmentsView.kt#vluofu");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1430690288, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsView (TLValuationRefurbishmentsView.kt:47)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            final ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume2;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume3;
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
            StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 503847689, "CC(remember):TLValuationRefurbishmentsView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1 tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1RememberedValue = new TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$1$1RememberedValue, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 503858014, "CC(remember):TLValuationRefurbishmentsView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1 tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1RememberedValue = new TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ScaffoldKt.m3990ScaffoldTvnljyQ(SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) tLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$2$1RememberedValue), ComposableLambdaKt.rememberComposableLambda(1985607340, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$3(navHostController, viewModel, stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, ComposableLambdaKt.rememberComposableLambda(1140136905, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$4(coroutineScope, viewModel, stateCollectAsState, navHostController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), FabPosition.INSTANCE.m3677getCenterERTFSPs(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, ComposableLambdaKt.rememberComposableLambda(1513144833, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$5(scrollStateRememberScrollState, stateCollectAsState, viewModel, navHostController, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 806903856, 396);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$6(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TLValuationRefurbishmentsView$lambda$4(final CoroutineScope coroutineScope, final TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, final State state, final NavHostController navHostController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:TLValuationRefurbishmentsView.kt#vluofu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1140136905, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsView.<anonymous> (TLValuationRefurbishmentsView.kt:77)");
            }
            if (TLValuationRefurbishmentsView$lambda$0(state).isAddButtonVisible()) {
                composer.startReplaceGroup(1217220322);
                ComposerKt.sourceInformation(composer, "82@3569L340,78@3406L503");
                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(165.0f));
                Integer numValueOf = Integer.valueOf(R.drawable.ic_add);
                ComposerKt.sourceInformationMarkerStart(composer, 454912765, "CC(remember):TLValuationRefurbishmentsView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(tLValuationRefurbishmentsViewModel) | composer.changed(state) | composer.changedInstance(navHostController);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$4$0$0(coroutineScope, tLValuationRefurbishmentsViewModel, state, navHostController);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                CCCFloatingActionButtonKt.CCCFloatingActionButton(modifierM2095width3ABfNKs, "ADD", numValueOf, (Function0) objRememberedValue, composer, 54, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1217734457);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRefurbishmentsView$lambda$4$0$0(CoroutineScope coroutineScope, TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, State state, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1(tLValuationRefurbishmentsViewModel, state, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentsView$lambda$3(final NavHostController navHostController, final TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@4205L100,94@3966L339:TLValuationRefurbishmentsView.kt#vluofu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1985607340, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsView.<anonymous> (TLValuationRefurbishmentsView.kt:94)");
            }
            String title = TLValuationRefurbishmentsView$lambda$0(state).getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 1203182512, "CC(remember):TLValuationRefurbishmentsView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController) | composer.changedInstance(tLValuationRefurbishmentsViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$3$0$0(navHostController, tLValuationRefurbishmentsViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc(title, false, true, true, false, true, 0.0f, null, (Function0) objRememberedValue, composer, 224640, 194);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRefurbishmentsView$lambda$3$0$0(NavHostController navHostController, TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel) {
        navHostController.popBackStack();
        tLValuationRefurbishmentsViewModel.onDismissed();
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentsView$lambda$5(ScrollState scrollState, State state, final TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, final NavHostController navHostController, PaddingValues padding, Composer composer, int i) {
        final State state2 = state;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer2, "CN(padding)106@4340L1756:TLValuationRefurbishmentsView.kt#vluofu");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(padding) ? 4 : 2) : i;
        int i3 = 1;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1513144833, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsView.<anonymous> (TLValuationRefurbishmentsView.kt:106)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(Dp.m9424constructorimpl(20.0f) + padding.getTop()), 0.0f, Dp.m9424constructorimpl(20.0f), 5, null), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            String str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1188504882, "C:TLValuationRefurbishmentsView.kt#vluofu");
            if (TLValuationRefurbishmentsView$lambda$0(state2).getRefurbishments().isEmpty()) {
                composer2.startReplaceGroup(-1188510680);
                ComposerKt.sourceInformation(composer2, "113@4638L131");
                TLValuationRefurbishmentsEmptyViewKt.TLValuationRefurbishmentsEmptyView(PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(75.0f), 7, null), composer2, 6);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1188307878);
                ComposerKt.sourceInformation(composer2, "117@4807L1265");
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, scrollState, false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1502857055, "C:TLValuationRefurbishmentsView.kt#vluofu");
                composer2.startReplaceGroup(2029731373);
                ComposerKt.sourceInformation(composer2, "*122@5092L340,119@4948L996,137@5969L63");
                for (final TLValuationRefurbishmentModel tLValuationRefurbishmentModel : TLValuationRefurbishmentsView$lambda$0(state2).getRefurbishments()) {
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1452751082, "CC(remember):TLValuationRefurbishmentsView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(tLValuationRefurbishmentsViewModel) | composer2.changedInstance(tLValuationRefurbishmentModel) | composer2.changed(state2) | composer2.changedInstance(navHostController);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$5$0$0$0$0$0(tLValuationRefurbishmentsViewModel, tLValuationRefurbishmentModel, state2, navHostController);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxWidth$default, false, null, null, null, (Function0) objRememberedValue, 15, null), Dp.m9424constructorimpl(55.0f)), Dp.m9424constructorimpl(18.0f), 0.0f, 2, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM2046paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -667876408, "C133@5673L54,134@5756L38,135@5828L43,135@5823L95:TLValuationRefurbishmentsView.kt#vluofu");
                    TextKt.m4297TextNvy7gAk(tLValuationRefurbishmentModel.getTitle(), null, Color.INSTANCE.m6617getGray0d7_KjU(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                    IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_thin, composer, 0), (String) null, (Modifier) null, Color.INSTANCE.m6617getGray0d7_KjU(), composer, Painter.$stable | 3120, 4);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    DividerKt.m3624HorizontalDivider9IZ8Weo(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(8.0f), 1, null), 0.0f, 0L, composer2, 6, 6);
                    state2 = state;
                    i3 = 1;
                    str = str;
                    str2 = str2;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit TLValuationRefurbishmentsView$lambda$5$0$0$0$0$0(TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, TLValuationRefurbishmentModel tLValuationRefurbishmentModel, State state, NavHostController navHostController) {
        tLValuationRefurbishmentsViewModel.onRefurbishmentSelected(tLValuationRefurbishmentModel);
        TLValuationRefurbishmentDetailModel selectedRefurbishment = TLValuationRefurbishmentsView$lambda$0(state).getSelectedRefurbishment();
        if (selectedRefurbishment != null) {
            NavController.navigate$default(navHostController, new NavigationRoutes.RefurbishmentsDetailView(selectedRefurbishment.toJson()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TLValuationRefurbishmentsModel TLValuationRefurbishmentsView$lambda$0(State<TLValuationRefurbishmentsModel> state) {
        return state.getValue();
    }
}
