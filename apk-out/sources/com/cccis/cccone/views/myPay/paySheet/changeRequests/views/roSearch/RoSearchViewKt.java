package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoRecentResultsViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoSearchResultsFoundViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.TipTileViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002"}, d2 = {"RoSearchView", "", "viewModel", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/views/roSearch/ROSearchViewModel;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/views/roSearch/ROSearchViewModel;Lcom/cccis/cccone/services/attachment/AttachmentService;Landroidx/compose/runtime/Composer;I)V", "androidApp", FirebaseAnalytics.Param.ITEMS, "", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RoSearchViewKt {
    static final Unit RoSearchView$lambda$3(ROSearchViewModel rOSearchViewModel, AttachmentService attachmentService, int i, Composer composer, int i2) {
        RoSearchView(rOSearchViewModel, attachmentService, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RoSearchView(final ROSearchViewModel viewModel, final AttachmentService attachmentService, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Composer composerStartRestartGroup = composer.startRestartGroup(-145947348);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RoSearchView)N(viewModel,attachmentService)31@1459L16,32@1503L33,37@1650L1178,34@1542L1292:RoSearchView.kt#3f9bg7");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(attachmentService) : composerStartRestartGroup.changedInstance(attachmentService) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-145947348, i2, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.RoSearchView (RoSearchView.kt:30)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getItems(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1478524941, "CC(remember):RoSearchView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, 0, ColorKt.getPrimaryBg(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-1885802243, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.RoSearchViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RoSearchViewKt.RoSearchView$lambda$2(viewModel, stateCollectAsState, mutableState, attachmentService, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879238, 446);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.RoSearchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoSearchViewKt.RoSearchView$lambda$3(viewModel, attachmentService, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RoSearchView$lambda$2(ROSearchViewModel rOSearchViewModel, State state, MutableState mutableState, AttachmentService attachmentService, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)39@1676L1142:RoSearchView.kt#3f9bg7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1885802243, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.RoSearchView.<anonymous> (RoSearchView.kt:39)");
            }
            Modifier modifierSystemBarsPadding = WindowInsetsPadding_androidKt.systemBarsPadding(Modifier.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierSystemBarsPadding);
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
            ComposerKt.sourceInformationMarkerStart(composer, 186126858, "C40@1742L30,42@1790L41,44@1849L30,46@1939L21,46@1897L907:RoSearchView.kt#3f9bg7");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composer, 6);
            RoSearchTopBarKt.RoSearchTopBar(rOSearchViewModel.getSearchViewModel(), composer, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composer, 6);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1167116985, "C:RoSearchView.kt#3f9bg7");
            composer.startReplaceGroup(-932182204);
            ComposerKt.sourceInformation(composer, "");
            for (Object obj : RoSearchView$lambda$0(state)) {
                if (obj instanceof NoRecentResultsViewModel) {
                    composer.startReplaceGroup(-99493197);
                    ComposerKt.sourceInformation(composer, "49@2102L21");
                    NoSearchResultsViewKt.NoSearchResultsView(composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof NoSearchResultsFoundViewModel) {
                    composer.startReplaceGroup(-99490445);
                    ComposerKt.sourceInformation(composer, "50@2188L21");
                    NoSearchResultsViewKt.NoSearchResultsView(composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof TipTileViewModel) {
                    composer.startReplaceGroup(-99488067);
                    ComposerKt.sourceInformation(composer, "");
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composer.startReplaceGroup(-99487199);
                        ComposerKt.sourceInformation(composer, "51@2289L35");
                        WorkfileSearchResultTipTileViewKt.WorkfileSearchResultTipTileView((TipTileViewModel) obj, composer, 0);
                    } else {
                        composer.startReplaceGroup(1210897764);
                    }
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                } else if (obj instanceof WorkFileSearchListViewModel) {
                    composer.startReplaceGroup(-99483822);
                    ComposerKt.sourceInformation(composer, "52@2387L276");
                    ROWorkfileSearchListViewModel rOWorkfileSearchListViewModel = new ROWorkfileSearchListViewModel((WorkFileSearchListViewModel) obj);
                    mutableState.setValue(Boolean.valueOf(rOWorkfileSearchListViewModel.getSearchItems().size() > rOSearchViewModel.getSearchTipCountThreshold()));
                    WorkfileSearchListViewKt.WorkfileSearchListView(rOWorkfileSearchListViewModel, attachmentService, composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof QuickSearchViewModel) {
                    composer.startReplaceGroup(-99473455);
                    ComposerKt.sourceInformation(composer, "56@2719L19");
                    QuickSearchViewKt.QuickSearchView((IQuickSearchViewModel) obj, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1211334244);
                    composer.endReplaceGroup();
                }
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    private static final List<Object> RoSearchView$lambda$0(State<? extends List<? extends Object>> state) {
        return state.getValue();
    }
}
