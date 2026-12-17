package com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.ComposeRememberingKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel;
import com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TLValuationConditionCategoryView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a%\u0010\u0005\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"TLValuationConditionCategoryView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;Landroidx/compose/runtime/Composer;I)V", "RatingsIndicatorView", "ratings", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "rating", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "(Ljava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;Landroidx/compose/runtime/Composer;I)V", "CircleView", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "CircleView-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "TLValuationConditionCategoryView_Column_Preview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationConditionCategoryViewKt {
    static final Unit CircleView_ek8zF_U$lambda$0(long j, int i, Composer composer, int i2) {
        m11435CircleViewek8zF_U(j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RatingsIndicatorView$lambda$1(List list, VehicleConditionRating vehicleConditionRating, int i, Composer composer, int i2) {
        RatingsIndicatorView(list, vehicleConditionRating, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TLValuationConditionCategoryView$lambda$6(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, int i, Composer composer, int i2) {
        TLValuationConditionCategoryView(tLValuationConditionCategoryViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TLValuationConditionCategoryView_Column_Preview$lambda$1(int i, Composer composer, int i2) {
        TLValuationConditionCategoryView_Column_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationConditionCategoryView(final TLValuationConditionCategoryViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(362621774);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationConditionCategoryView)N(viewModel)69@3509L52,70@3605L7,71@3648L7,72@3697L7,73@3736L7,74@3767L34,76@3851L227,76@3832L246,125@5412L174,132@5643L484,147@6129L2374,123@5342L3161:TLValuationConditionCategoryView.kt#y91tc0");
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
                ComposerKt.traceEventStart(362621774, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryView (TLValuationConditionCategoryView.kt:68)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume2;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume3;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 587186224, "CC(remember):TLValuationConditionCategoryView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 587189105, "CC(remember):TLValuationConditionCategoryView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$lambda$2$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LoadingViewController loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue2, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 587239004, "CC(remember):TLValuationConditionCategoryView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1 tLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || tLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1RememberedValue = new TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(tLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) tLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$1$1RememberedValue), ComposableLambdaKt.rememberComposableLambda(411943186, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$lambda$4(viewModel, loadingViewController, navHostController, applicationDialog, context, stateCollectAsState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-15335779, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$lambda$5(stateCollectAsState, viewModel, navHostController, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 444);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$lambda$6(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController TLValuationConditionCategoryView$lambda$2$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return LoadingViewController.Companion.create$default(companion, (Activity) context, TLValuationRequestViewModel.INSTANCE.getSavePromptTitle(), TLValuationRequestViewModel.INSTANCE.getSavePromptMessage(), false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TLValuationConditionCategoryView$onSave(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, LoadingViewController loadingViewController, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Context context) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationConditionCategoryViewModel), null, null, new TLValuationConditionCategoryViewKt$TLValuationConditionCategoryView$onSave$1(loadingViewController, tLValuationConditionCategoryViewModel, mutableState, navHostController, applicationDialog, context, null), 3, null);
    }

    static final Unit TLValuationConditionCategoryView$lambda$4(final TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, final LoadingViewController loadingViewController, final NavHostController navHostController, final ApplicationDialog applicationDialog, final Context context, State state, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C139@5896L221,133@5657L460:TLValuationConditionCategoryView.kt#y91tc0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(411943186, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryView.<anonymous> (TLValuationConditionCategoryView.kt:133)");
            }
            String title = TLValuationConditionCategoryView$lambda$0(state).getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 740418831, "CC(remember):TLValuationConditionCategoryView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationConditionCategoryViewModel) | composer.changedInstance(loadingViewController) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$lambda$4$0$0(tLValuationConditionCategoryViewModel, navHostController, loadingViewController, mutableState, applicationDialog, context);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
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
    public static final Unit TLValuationConditionCategoryView$lambda$4$0$0(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, NavHostController navHostController, LoadingViewController loadingViewController, MutableState mutableState, ApplicationDialog applicationDialog, Context context) {
        if (tLValuationConditionCategoryViewModel.isDirty()) {
            TLValuationConditionCategoryView$onSave(tLValuationConditionCategoryViewModel, loadingViewController, mutableState, navHostController, applicationDialog, context);
        } else {
            navHostController.popBackStack();
            tLValuationConditionCategoryViewModel.onDismissed();
        }
        return Unit.INSTANCE;
    }

    static final Unit TLValuationConditionCategoryView$lambda$5(State state, final TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, final NavHostController navHostController, PaddingValues padding, Composer composer, int i) {
        final State state2 = state;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer2, "CN(padding)154@6402L21,149@6151L2346:TLValuationConditionCategoryView.kt#y91tc0");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(padding) ? 4 : 2) : i;
        int i3 = 0;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-15335779, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryView.<anonymous> (TLValuationConditionCategoryView.kt:149)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(0.0f));
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(Dp.m9424constructorimpl(20.0f) + padding.getTop()), 0.0f, Dp.m9424constructorimpl(20.0f), 5, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            int i4 = 1341605231;
            String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            int i5 = 6;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            int i6 = -1159599143;
            String str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int i7 = 2093002350;
            String str4 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1316424611, "C:TLValuationConditionCategoryView.kt#y91tc0");
            composer2.startReplaceGroup(-2035744145);
            ComposerKt.sourceInformation(composer2, "*158@6529L1944");
            for (final VehicleConditionDetailModel vehicleConditionDetailModel : TLValuationConditionCategoryView$lambda$0(state2).getCategories()) {
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(55.0f));
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, i4, str);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center, Alignment.INSTANCE.getStart(), composer2, i5);
                ComposerKt.sourceInformationMarkerStart(composer2, i6, str2);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str3);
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
                ComposerKt.sourceInformationMarkerStart(composer2, i7, str4);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -2081944830, "C166@6870L497,162@6693L1721,201@8436L19:TLValuationConditionCategoryView.kt#y91tc0");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -344249776, "CC(remember):TLValuationConditionCategoryView.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(tLValuationConditionCategoryViewModel) | composer2.changedInstance(vehicleConditionDetailModel) | composer2.changed(state2) | composer2.changedInstance(navHostController);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView$lambda$5$0$0$0$0$0(tLValuationConditionCategoryViewModel, vehicleConditionDetailModel, state2, navHostController);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxWidth$default, false, null, null, null, (Function0) objRememberedValue, 15, null), Dp.m9424constructorimpl(18.0f), 0.0f, 2, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(24.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, centerVertically, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str2);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM2046paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str3);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -1077242682, "C180@7622L227,195@8244L148:TLValuationConditionCategoryView.kt#y91tc0");
                String name = vehicleConditionDetailModel.getName();
                long sp = TextUnitKt.getSp(15);
                String str5 = str3;
                long midGrey = ColorKt.getMidGrey();
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                String str6 = str;
                String str7 = str4;
                String str8 = str2;
                TextKt.m4297TextNvy7gAk(name, modifierWeight$default, midGrey, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262120);
                if (vehicleConditionDetailModel.getDisplayWarningIndicator()) {
                    composer.startReplaceGroup(-1076972270);
                    ComposerKt.sourceInformation(composer, "189@7988L50,188@7939L253");
                    ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_valuation_info, composer, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | 432, 120);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1076675321);
                    composer.endReplaceGroup();
                }
                RatingsIndicatorView(vehicleConditionDetailModel.getRatings(), vehicleConditionDetailModel.getRating(), composer, 0);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i3 = 0;
                str4 = str7;
                i7 = 2093002350;
                str3 = str5;
                str2 = str8;
                i4 = 1341605231;
                i6 = -1159599143;
                str = str6;
                i5 = 6;
                state2 = state;
            }
            composer.endReplaceGroup();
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
    public static final Unit TLValuationConditionCategoryView$lambda$5$0$0$0$0$0(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, VehicleConditionDetailModel vehicleConditionDetailModel, State state, NavHostController navHostController) {
        tLValuationConditionCategoryViewModel.onVehicleConditionCategoryTapped(vehicleConditionDetailModel);
        VehicleConditionDetailModel selectedVehicleCondition = TLValuationConditionCategoryView$lambda$0(state).getSelectedVehicleCondition();
        if (selectedVehicleCondition != null) {
            NavController.navigate$default(navHostController, new NavigationRoutes.VehicleConditionDetailView(selectedVehicleCondition.toJson()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static final void RatingsIndicatorView(final List<VehicleConditionRatingModel> ratings, final VehicleConditionRating vehicleConditionRating, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(ratings, "ratings");
        Composer composerStartRestartGroup = composer.startRestartGroup(581963359);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RatingsIndicatorView)N(ratings,rating)213@8637L371:TLValuationConditionCategoryView.kt#y91tc0");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(ratings) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(vehicleConditionRating == null ? -1 : vehicleConditionRating.ordinal()) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(581963359, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.RatingsIndicatorView (TLValuationConditionCategoryView.kt:212)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 250773845, "C:TLValuationConditionCategoryView.kt#y91tc0");
            composerStartRestartGroup.startReplaceGroup(-823194266);
            ComposerKt.sourceInformation(composerStartRestartGroup, "");
            for (VehicleConditionRatingModel vehicleConditionRatingModel : ratings) {
                if ((vehicleConditionRating != null ? vehicleConditionRating.getRawValue() : null) != null && vehicleConditionRatingModel.getRating() != null) {
                    composerStartRestartGroup.startReplaceGroup(-1594404903);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "216@8812L96");
                    VehicleConditionRating rating = vehicleConditionRatingModel.getRating();
                    Intrinsics.checkNotNull(rating);
                    m11435CircleViewek8zF_U(rating.getRawValue().byteValue() >= vehicleConditionRating.getRawValue().byteValue() ? ColorKt.getPrimaryBlue() : ColorsKt.getDisabledGrey(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1594273959);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "218@8946L32");
                    m11435CircleViewek8zF_U(ColorsKt.getDisabledGrey(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationConditionCategoryViewKt.RatingsIndicatorView$lambda$1(ratings, vehicleConditionRating, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: CircleView-ek8zF_U, reason: not valid java name */
    public static final void m11435CircleViewek8zF_U(long j, Composer composer, final int i) {
        int i2;
        final long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(59983199);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircleView)N(color:c#ui.graphics.Color)226@9059L124:TLValuationConditionCategoryView.kt#y91tc0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            j2 = j;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(59983199, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.CircleView (TLValuationConditionCategoryView.kt:225)");
            }
            j2 = j;
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), RoundedCornerShapeKt.getCircleShape()), j2, null, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationConditionCategoryViewKt.CircleView_ek8zF_U$lambda$0(j2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void TLValuationConditionCategoryView_Column_Preview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1856915888);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationConditionCategoryView_Column_Preview)249@9801L974:TLValuationConditionCategoryView.kt#y91tc0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1856915888, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryView_Column_Preview (TLValuationConditionCategoryView.kt:240)");
            }
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            List listListOf = CollectionsKt.listOf((Object[]) new VehicleConditionRatingModel[]{new VehicleConditionRatingModel(VehicleConditionRating.Rating0, "One", false, z, (List) null, 28, (DefaultConstructorMarker) null), new VehicleConditionRatingModel(VehicleConditionRating.Rating1, "Two", z, z2, (List) null, 28, (DefaultConstructorMarker) null), new VehicleConditionRatingModel(VehicleConditionRating.Rating2, "Three", z2, z3, (List) null, 28, (DefaultConstructorMarker) null), new VehicleConditionRatingModel(VehicleConditionRating.Rating3, "Four", z3, false, (List) null, 28, (DefaultConstructorMarker) null)});
            VehicleConditionRating vehicleConditionRating = VehicleConditionRating.Rating2;
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(55.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 622380635, "C255@9967L802:TLValuationConditionCategoryView.kt#y91tc0");
            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(SizeKt.fillMaxWidth$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Dp.m9424constructorimpl(18.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(24.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2044padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1412599428, "C263@10250L176,271@10473L50,270@10440L189,276@10643L116:TLValuationConditionCategoryView.kt#y91tc0");
            TextKt.m4297TextNvy7gAk("MECHANICAL", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ColorKt.getSecondaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24966, 0, 262120);
            composerStartRestartGroup = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_valuation_info, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 432, 120);
            RatingsIndicatorView(listListOf, vehicleConditionRating, composerStartRestartGroup, 48);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView_Column_Preview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TLValuationConditionCategoryModel TLValuationConditionCategoryView$lambda$0(State<TLValuationConditionCategoryModel> state) {
        return state.getValue();
    }
}
