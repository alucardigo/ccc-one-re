package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.ComposeRememberingKt;
import com.cccis.cccone.app.ui.compose.component.SimpleLabelKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.framework.ui.android.ApplicationDialog;
import io.ktor.http.LinkHeader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationRequestDetailCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a9\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002"}, d2 = {"TLValuationRequestDetailCardView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;Landroidx/compose/runtime/Composer;I)V", "DetailRowView", LinkHeader.Parameters.Title, "", "id", "Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/DetailRowViewId;", "isCompleted", "", "onSelectedChange", "Lkotlin/Function1;", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/DetailRowViewId;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Preview_DetailRowView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "rowSelectionId", "selectedId"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestDetailCardViewKt {

    /* JADX INFO: compiled from: TLValuationRequestDetailCardView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetailRowViewId.values().length];
            try {
                iArr[DetailRowViewId.Claim.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailRowViewId.Details.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetailRowViewId.Condition.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DetailRowViewId.Refurbishment.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit DetailRowView$lambda$2(String str, DetailRowViewId detailRowViewId, boolean z, Function1 function1, int i, Composer composer, int i2) {
        DetailRowView(str, detailRowViewId, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_DetailRowView$lambda$4(int i, Composer composer, int i2) {
        Preview_DetailRowView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRequestDetailCardView$lambda$7(TLValuationRequestViewModel tLValuationRequestViewModel, int i, Composer composer, int i2) {
        TLValuationRequestDetailCardView(tLValuationRequestViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationRequestDetailCardView(final TLValuationRequestViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        MutableState mutableState;
        DetailRowViewId detailRowViewId;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1279420802);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationRequestDetailCardView)N(viewModel)66@2725L16,67@2768L51,68@2863L7,69@2906L7,70@2945L7,72@3002L91,72@2983L110,81@3279L19,82@3305L1635,76@3099L1841:TLValuationRequestDetailCardView.kt#jgilq6");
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
                ComposerKt.traceEventStart(-1279420802, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardView (TLValuationRequestDetailCardView.kt:65)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1162738863, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ApplicationDialog applicationDialog = (ApplicationDialog) objConsume2;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1162731335, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$4$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LoadingViewController loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue2, composerStartRestartGroup, 0);
            CardKt.Card(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(12.0f)), null, CardDefaults.INSTANCE.m3370cardElevationaqJV_2Y(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-1785042484, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$5(stateCollectAsState, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 20);
            composer2 = composerStartRestartGroup;
            if (TLValuationRequestDetailCardView$lambda$2(mutableState2) != null) {
                composer2.startReplaceGroup(-1682919534);
                ComposerKt.sourceInformation(composer2, "");
                DetailRowViewId detailRowViewIdTLValuationRequestDetailCardView$lambda$2 = TLValuationRequestDetailCardView$lambda$2(mutableState2);
                int i3 = detailRowViewIdTLValuationRequestDetailCardView$lambda$2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[detailRowViewIdTLValuationRequestDetailCardView$lambda$2.ordinal()];
                if (i3 == 1) {
                    mutableState = mutableState2;
                    detailRowViewId = null;
                    composer2.startReplaceGroup(-1682903941);
                    composer2.endReplaceGroup();
                    viewModel.onInsuranceRowSelected();
                    NavController.navigate$default(navHostController, NavigationRoutes.InsuranceView.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                } else if (i3 == 2) {
                    mutableState = mutableState2;
                    detailRowViewId = null;
                    composer2.startReplaceGroup(-1682726931);
                    composer2.endReplaceGroup();
                    viewModel.onValuationDetailsRowSelected();
                    NavController.navigate$default(navHostController, NavigationRoutes.ValuationDetailsView.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                } else if (i3 == 3) {
                    detailRowViewId = null;
                    composer2.startReplaceGroup(-1682504134);
                    ComposerKt.sourceInformation(composer2, "142@5468L1066");
                    CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(viewModel);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1162651448, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(viewModel) | composer2.changedInstance(loadingViewController) | composer2.changedInstance(navHostController) | composer2.changedInstance(applicationDialog);
                    TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1 tLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance2 || tLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState2;
                        tLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1RememberedValue = new TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1(viewModel, loadingViewController, applicationDialog, navHostController, null);
                        composer2.updateRememberedValue(tLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1RememberedValue);
                    } else {
                        mutableState = mutableState2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    BuildersKt__Builders_commonKt.launch$default(viewModelScope, null, null, (Function2) tLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1RememberedValue, 3, null);
                    composer2.endReplaceGroup();
                } else if (i3 == 4) {
                    composer2.startReplaceGroup(-1681367023);
                    composer2.endReplaceGroup();
                    viewModel.onRefurbishmentsRowSelected();
                    NavController.navigate$default(navHostController, NavigationRoutes.RefurbishmentsView.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                    mutableState = mutableState2;
                    detailRowViewId = null;
                } else {
                    composer2.startReplaceGroup(-1681200801);
                    composer2.endReplaceGroup();
                    throw new CCCException("Unsupported Request Section Id: " + TLValuationRequestDetailCardView$lambda$2(mutableState2), null, 2, null);
                }
                mutableState.setValue(detailRowViewId);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1681057116);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$7(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final DetailRowViewId TLValuationRequestDetailCardView$lambda$2(MutableState<DetailRowViewId> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController TLValuationRequestDetailCardView$lambda$4$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return companion.create((Activity) context, "Please wait...");
    }

    static final Unit TLValuationRequestDetailCardView$lambda$5(State state, final MutableState mutableState, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C83@3315L1619:TLValuationRequestDetailCardView.kt#jgilq6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1785042484, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardView.<anonymous> (TLValuationRequestDetailCardView.kt:83)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, Dp.m9424constructorimpl(10.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 150006787, "C88@3474L295,98@3783L19,99@3815L40,105@4069L23,101@3869L237,111@4335L23,107@4119L253,117@4603L23,113@4385L255,123@4887L23,119@4653L271:TLValuationRequestDetailCardView.kt#jgilq6");
            TextKt.m4297TextNvy7gAk("REQUEST DETAIL", PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(33.0f)), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597878, 0, 262056);
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f)), composer, 6);
            String title = TLValuationRequestDetailCardView$lambda$0(state).getClaimInfo().getTitle();
            DetailRowViewId detailRowViewId = DetailRowViewId.Claim;
            boolean zIsCompleted = TLValuationRequestDetailCardView$lambda$0(state).getClaimInfo().isCompleted();
            ComposerKt.sourceInformationMarkerStart(composer, -549332787, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$5$0$0$0(mutableState, (DetailRowViewId) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DetailRowView(title, detailRowViewId, zIsCompleted, (Function1) objRememberedValue, composer, 3120);
            String title2 = TLValuationRequestDetailCardView$lambda$0(state).getValuationDetails().getTitle();
            DetailRowViewId detailRowViewId2 = DetailRowViewId.Details;
            boolean zIsCompleted2 = TLValuationRequestDetailCardView$lambda$0(state).getValuationDetails().isCompleted();
            ComposerKt.sourceInformationMarkerStart(composer, -549324275, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$5$0$1$0(mutableState, (DetailRowViewId) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DetailRowView(title2, detailRowViewId2, zIsCompleted2, (Function1) objRememberedValue2, composer, 3120);
            String title3 = TLValuationRequestDetailCardView$lambda$0(state).getVehicleCondition().getTitle();
            DetailRowViewId detailRowViewId3 = DetailRowViewId.Condition;
            boolean zIsCompleted3 = TLValuationRequestDetailCardView$lambda$0(state).getVehicleCondition().isCompleted();
            ComposerKt.sourceInformationMarkerStart(composer, -549315699, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$5$0$2$0(mutableState, (DetailRowViewId) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DetailRowView(title3, detailRowViewId3, zIsCompleted3, (Function1) objRememberedValue3, composer, 3120);
            String str = TLValuationRequestDetailCardView$lambda$0(state).getRefurbishments().getTitle() + " (optional)";
            DetailRowViewId detailRowViewId4 = DetailRowViewId.Refurbishment;
            boolean zIsCompleted4 = TLValuationRequestDetailCardView$lambda$0(state).getRefurbishments().isCompleted();
            ComposerKt.sourceInformationMarkerStart(composer, -549306611, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationRequestDetailCardViewKt.TLValuationRequestDetailCardView$lambda$5$0$3$0(mutableState, (DetailRowViewId) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DetailRowView(str, detailRowViewId4, zIsCompleted4, (Function1) objRememberedValue4, composer, 3120);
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
    public static final Unit TLValuationRequestDetailCardView$lambda$5$0$0$0(MutableState mutableState, DetailRowViewId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestDetailCardView$lambda$5$0$1$0(MutableState mutableState, DetailRowViewId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestDetailCardView$lambda$5$0$2$0(MutableState mutableState, DetailRowViewId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRequestDetailCardView$lambda$5$0$3$0(MutableState mutableState, DetailRowViewId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    public static final void DetailRowView(final String title, final DetailRowViewId id, final boolean z, final Function1<? super DetailRowViewId, Unit> onSelectedChange, Composer composer, final int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(onSelectedChange, "onSelectedChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1616586963);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DetailRowView)N(title,id,isCompleted,onSelectedChange)193@7226L52,188@7074L1375:TLValuationRequestDetailCardView.kt#jgilq6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(id.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSelectedChange) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1616586963, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.DetailRowView (TLValuationRequestDetailCardView.kt:187)");
            }
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(55.0f)), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1238099265, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            boolean z2 = ((i2 & 7168) == 2048) | ((i2 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRequestDetailCardViewKt.DetailRowView$lambda$0$0(onSelectedChange, id);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2046paddingVpY3zN4$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 622627094, "C198@7351L814,225@8175L38,229@8319L42,227@8223L220:TLValuationRequestDetailCardView.kt#jgilq6");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(13.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1810560147, "C217@7992L163:TLValuationRequestDetailCardView.kt#jgilq6");
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1810582094);
                ComposerKt.sourceInformation(composerStartRestartGroup, "204@7575L51,203@7539L239");
                i3 = 0;
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_valuation_check, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), ColorKt.getGreen(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i3 = 0;
                composerStartRestartGroup.startReplaceGroup(1810837193);
                ComposerKt.sourceInformation(composerStartRestartGroup, "210@7816L148");
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            int i4 = i3;
            SimpleLabelKt.m10696SimpleLabelcf5BqRc(title, 12, ColorKt.getMidGrey(), FontWeight.INSTANCE.getMedium(), composerStartRestartGroup, (i2 & 14) | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, i4);
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.framework.ui.R.drawable.ic_chevron_right, composerStartRestartGroup, i4), "go next", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(7.0f), Dp.m9424constructorimpl(12.0f)), ColorKt.getMidGrey(), composerStartRestartGroup, Painter.$stable | 3504, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestDetailCardViewKt.DetailRowView$lambda$2(title, id, z, onSelectedChange, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRowView$lambda$0$0(Function1 function1, DetailRowViewId detailRowViewId) {
        function1.invoke(detailRowViewId);
        return Unit.INSTANCE;
    }

    public static final void Preview_DetailRowView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(255938061);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_DetailRowView)240@8527L51,254@8962L861,249@8810L1013:TLValuationRequestDetailCardView.kt#jgilq6");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(255938061, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.Preview_DetailRowView (TLValuationRequestDetailCardView.kt:239)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1143342464, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Map mapMapOf = MapsKt.mapOf(TuplesKt.to(DetailRowViewId.Claim, "Claim"), TuplesKt.to(DetailRowViewId.Details, "Details"), TuplesKt.to(DetailRowViewId.Condition, "Condition"), TuplesKt.to(DetailRowViewId.Refurbishment, "Refurbishment"));
            CardKt.Card(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(12.0f)), null, null, null, ComposableLambdaKt.rememberComposableLambda(2029317083, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationRequestDetailCardViewKt.Preview_DetailRowView$lambda$3(mapMapOf, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestDetailCardViewKt.Preview_DetailRowView$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_DetailRowView$lambda$3(Map map, final MutableState mutableState, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C255@8972L845:TLValuationRequestDetailCardView.kt#jgilq6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029317083, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.Preview_DetailRowView.<anonymous> (TLValuationRequestDetailCardView.kt:255)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, Dp.m9424constructorimpl(10.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 320620122, "C260@9131L295,270@9440L19,271@9472L40:TLValuationRequestDetailCardView.kt#jgilq6");
            TextKt.m4297TextNvy7gAk("REQUEST DETAIL", PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(33.0f)), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597878, 0, 262056);
            Composer composer2 = composer;
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer2, 0, 7);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f)), composer2, 6);
            composer2.startReplaceGroup(564544902);
            ComposerKt.sourceInformation(composer2, "*277@9716L19,274@9582L211");
            for (DetailRowViewId detailRowViewId : DetailRowViewId.getEntries()) {
                String strName = (String) map.get(detailRowViewId);
                if (strName == null) {
                    strName = detailRowViewId.name();
                }
                ComposerKt.sourceInformationMarkerStart(composer2, 985328774, "CC(remember):TLValuationRequestDetailCardView.kt#9igjgp");
                Object objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TLValuationRequestDetailCardViewKt.Preview_DetailRowView$lambda$3$0$0$0$0(mutableState, (DetailRowViewId) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                DetailRowView(strName, detailRowViewId, true, (Function1) objRememberedValue, composer2, 3456);
                composer2 = composer;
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
    public static final Unit Preview_DetailRowView$lambda$3$0$0$0$0(MutableState mutableState, DetailRowViewId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    private static final TLValuationRequestModel TLValuationRequestDetailCardView$lambda$0(State<TLValuationRequestModel> state) {
        return state.getValue();
    }
}
