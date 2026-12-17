package com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ListHeaderViewKt;
import com.cccis.cccone.views.roSearch.RepairOrderSearchViewModelKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VendorSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"SelectedVendorSavedStateKey", "", "VendorSearchView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;Landroidx/compose/runtime/Composer;I)V", "NoVendorSearchResultsView", LinkHeader.Parameters.Title, "subTitle", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel;", "isSearching", "", "searchText"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VendorSearchViewKt {
    public static final String SelectedVendorSavedStateKey = "selectedVendorJson";

    static final Unit NoVendorSearchResultsView$lambda$1(String str, String str2, int i, Composer composer, int i2) {
        NoVendorSearchResultsView(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VendorSearchView$lambda$7(VendorSearchViewModel vendorSearchViewModel, int i, Composer composer, int i2) {
        VendorSearchView(vendorSearchViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void VendorSearchView(final VendorSearchViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-315801053);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VendorSearchView)N(viewModel)42@1856L16,43@1902L39,44@1996L16,45@2059L16,46@2119L7,48@2159L44,48@2132L71,53@2236L337,64@2593L3744,52@2209L4134:VendorSearchView.kt#fvfalt");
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
                ComposerKt.traceEventStart(-315801053, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchView (VendorSearchView.kt:41)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1457870666, "CC(remember):VendorSearchView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new VendorSearchBarViewModel();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final VendorSearchBarViewModel vendorSearchBarViewModel = (VendorSearchBarViewModel) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vendorSearchBarViewModel.isSearching(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(vendorSearchBarViewModel.getText(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            String strVendorSearchView$lambda$3 = VendorSearchView$lambda$3(stateCollectAsState3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1457878895, "CC(remember):VendorSearchView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changed(stateCollectAsState3);
            VendorSearchViewKt$VendorSearchView$1$1 vendorSearchViewKt$VendorSearchView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || vendorSearchViewKt$VendorSearchView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                vendorSearchViewKt$VendorSearchView$1$1RememberedValue = new VendorSearchViewKt$VendorSearchView$1$1(viewModel, stateCollectAsState3, null);
                composerStartRestartGroup.updateRememberedValue(vendorSearchViewKt$VendorSearchView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(strVendorSearchView$lambda$3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) vendorSearchViewKt$VendorSearchView$1$1RememberedValue, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(372886495, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VendorSearchViewKt.VendorSearchView$lambda$5(navHostController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1314484492, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VendorSearchViewKt.VendorSearchView$lambda$6(vendorSearchBarViewModel, viewModel, stateCollectAsState2, navHostController, stateCollectAsState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VendorSearchViewKt.VendorSearchView$lambda$7(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit VendorSearchView$lambda$5(final NavHostController navHostController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C59@2481L68,54@2250L313:VendorSearchView.kt#fvfalt");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(372886495, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchView.<anonymous> (VendorSearchView.kt:54)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1861644035, "CC(remember):VendorSearchView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VendorSearchViewKt.VendorSearchView$lambda$5$0$0(navHostController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Vendors", false, true, true, false, true, 0.0f, null, (Function0) objRememberedValue, composer, 200070, 210);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorSearchView$lambda$5$0$0(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    static final Unit VendorSearchView$lambda$6(VendorSearchBarViewModel vendorSearchBarViewModel, final VendorSearchViewModel vendorSearchViewModel, State state, final NavHostController navHostController, final State state2, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)65@2618L3709:VendorSearchView.kt#fvfalt");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1314484492, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchView.<anonymous> (VendorSearchView.kt:65)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getPrimaryBg(), null, 2, null), 0.0f, 1, null), padding);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
            ComposerKt.sourceInformationMarkerStart(composer, 521023050, "C75@3058L78,74@2993L21,71@2810L344:VendorSearchView.kt#fvfalt");
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(23.0f), 0.0f, Dp.m9424constructorimpl(13.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2095021688, "CC(remember):VendorSearchView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(vendorSearchViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VendorSearchViewKt.VendorSearchView$lambda$6$0$0$0(vendorSearchViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2095019551, "CC(remember):VendorSearchView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(vendorSearchViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VendorSearchViewKt.VendorSearchView$lambda$6$0$1$0(vendorSearchViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            VendorSearchBarViewKt.VendorSearchBarView(modifierM2048paddingqDBjuR0$default, vendorSearchBarViewModel, function1, (Function0) objRememberedValue2, composer, 6, 0);
            if (VendorSearchView$lambda$2(state)) {
                composer.startReplaceGroup(521333638);
                ComposerKt.sourceInformation(composer, "85@3444L27,86@3494L1071,81@3211L1354");
                CardKt.Card(PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(10.0f)), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), null, CardDefaults.INSTANCE.m3372elevatedCardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(363503415, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VendorSearchViewKt.VendorSearchView$lambda$6$0$2(vendorSearchViewModel, navHostController, state2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 196614, 20);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(522732668);
                ComposerKt.sourceInformation(composer, "112@4815L27,113@4865L1430,109@4611L1684");
                CardKt.Card(PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(10.0f)), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), null, CardDefaults.INSTANCE.m3372elevatedCardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(942648192, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VendorSearchViewKt.VendorSearchView$lambda$6$0$3(vendorSearchViewModel, navHostController, state2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 196614, 20);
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
    public static final Unit VendorSearchView$lambda$6$0$1$0(VendorSearchViewModel vendorSearchViewModel) {
        vendorSearchViewModel.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorSearchView$lambda$6$0$0$0(VendorSearchViewModel vendorSearchViewModel, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        vendorSearchViewModel.search(text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorSearchView$lambda$6$0$2(final VendorSearchViewModel vendorSearchViewModel, final NavHostController navHostController, State state, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C87@3520L25:VendorSearchView.kt#fvfalt");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(363503415, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchView.<anonymous>.<anonymous>.<anonymous> (VendorSearchView.kt:87)");
            }
            ListHeaderViewKt.ListHeaderView(RepairOrderSearchViewModelKt.DEFAULT_RESULTS_LABEL, composer, 6);
            if (VendorSearchView$lambda$0(state).getSearchResults().isEmpty()) {
                composer.startReplaceGroup(1517802432);
                ComposerKt.sourceInformation(composer, "90@3636L211");
                NoVendorSearchResultsView(vendorSearchViewModel.getEmptySearchResultsTitle(), vendorSearchViewModel.getEmptySearchResultsSubTitle(), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1518085555);
                ComposerKt.sourceInformation(composer, "97@4046L441,95@3909L608");
                List<VendorModel> searchResults = VendorSearchView$lambda$0(state).getSearchResults();
                ComposerKt.sourceInformationMarkerStart(composer, 1434448944, "CC(remember):VendorSearchView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(vendorSearchViewModel) | composer.changedInstance(navHostController);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VendorSearchViewKt.VendorSearchView$lambda$6$0$2$0$0(vendorSearchViewModel, navHostController, (VendorModel) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VendorSearchResultsViewKt.VendorSearchResultsView(searchResults, (Function1) objRememberedValue, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorSearchView$lambda$6$0$2$0$0(VendorSearchViewModel vendorSearchViewModel, NavHostController navHostController, VendorModel vendor) {
        SavedStateHandle savedStateHandle;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        vendorSearchViewModel.onVendorSelected(vendor);
        NavBackStackEntry previousBackStackEntry = navHostController.getPreviousBackStackEntry();
        if (previousBackStackEntry != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.set(SelectedVendorSavedStateKey, vendor.toJson());
        }
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorSearchView$lambda$6$0$3(final VendorSearchViewModel vendorSearchViewModel, final NavHostController navHostController, State state, ColumnScope Card, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C114@4891L38:VendorSearchView.kt#fvfalt");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(Card) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(942648192, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchView.<anonymous>.<anonymous>.<anonymous> (VendorSearchView.kt:114)");
            }
            ListHeaderViewKt.ListHeaderView("ON THIS REPAIR ORDER", composer, 6);
            if (VendorSearchView$lambda$0(state).getRepairOrderVendors().isEmpty()) {
                composer.startReplaceGroup(1936282303);
                ComposerKt.sourceInformation(composer, "117@5025L547");
                int iM9277getCentere0LSkKk = TextAlign.INSTANCE.m9277getCentere0LSkKk();
                TextKt.m4297TextNvy7gAk("No vendors found", Card.align(PaddingKt.m2044padding3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(30.0f)), Alignment.INSTANCE.getCenterHorizontally()), ColorsKt.getLightText(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, TextAlign.m9270boximpl(iM9277getCentere0LSkKk), 0L, 0, false, 0, 0, null, null, composer, 24966, 0, 261096);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1936860453);
                ComposerKt.sourceInformation(composer, "131@5776L441,129@5634L613");
                List<VendorModel> repairOrderVendors = VendorSearchView$lambda$0(state).getRepairOrderVendors();
                ComposerKt.sourceInformationMarkerStart(composer, -353157351, "CC(remember):VendorSearchView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(vendorSearchViewModel) | composer.changedInstance(navHostController);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VendorSearchViewKt.VendorSearchView$lambda$6$0$3$0$0(vendorSearchViewModel, navHostController, (VendorModel) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VendorSearchResultsViewKt.VendorSearchResultsView(repairOrderVendors, (Function1) objRememberedValue, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorSearchView$lambda$6$0$3$0$0(VendorSearchViewModel vendorSearchViewModel, NavHostController navHostController, VendorModel vendor) {
        SavedStateHandle savedStateHandle;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        vendorSearchViewModel.onVendorSelected(vendor);
        NavBackStackEntry previousBackStackEntry = navHostController.getPreviousBackStackEntry();
        if (previousBackStackEntry != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.set(SelectedVendorSavedStateKey, vendor.toJson());
        }
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    public static final void NoVendorSearchResultsView(final String title, String subTitle, Composer composer, final int i) {
        int i2;
        final String str;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1360684332);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoVendorSearchResultsView)N(title,subTitle)150@6428L837:VendorSearchView.kt#fvfalt");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(title) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(subTitle) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            str = subTitle;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1360684332, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.NoVendorSearchResultsView (VendorSearchView.kt:149)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -292050264, "C156@6586L673:VendorSearchView.kt#fvfalt");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1147910971, "C160@6714L48,159@6681L253,166@6947L114,171@7074L175:VendorSearchView.kt#fvfalt");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.nosearchresults, composerStartRestartGroup, 0), (String) null, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(52.0f)), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 7, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 432, 120);
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk(title, null, ColorsKt.getGrey46(), null, TextUnitKt.getSp(20), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i3 & 14) | 24960, 0, 262122);
            long sp = TextUnitKt.getSp(15);
            str = subTitle;
            TextKt.m4297TextNvy7gAk(str, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(11.0f), 0.0f, 0.0f, 13, null), ColorsKt.getGrey46(), null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, ((i3 >> 3) & 14) | 25008, 0, 262120);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VendorSearchViewKt.NoVendorSearchResultsView$lambda$1(title, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final VendorSearchModel VendorSearchView$lambda$0(State<VendorSearchModel> state) {
        return state.getValue();
    }

    private static final boolean VendorSearchView$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VendorSearchView$lambda$3(State<String> state) {
        return state.getValue();
    }
}
