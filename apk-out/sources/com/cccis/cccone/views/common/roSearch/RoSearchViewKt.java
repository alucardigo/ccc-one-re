package com.cccis.cccone.views.common.roSearch;

import android.os.Build;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.ScaffoldKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoRecentResultsViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoSearchResultsFoundViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.TipTileViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchListViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.NoSearchResultsViewKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.QuickSearchViewKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ROWorkfileSearchListViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListViewKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultTipTileViewKt;
import com.cccis.cccone.views.roSearch.IRoSearchModel;
import com.cccis.cccone.views.roSearch.RepairOrderQuickSearchModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u008a\u0084\u0002"}, d2 = {"RoSearchView", "", "viewModel", "Lcom/cccis/cccone/views/roSearch/IRoSearchModel;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "wfSearchResultHandler", "Lkotlin/Function1;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "onBackAction", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/roSearch/IRoSearchModel;Lcom/cccis/cccone/services/attachment/AttachmentService;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", FirebaseAnalytics.Param.ITEMS, "", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RoSearchViewKt {
    static final Unit RoSearchView$lambda$4(IRoSearchModel iRoSearchModel, AttachmentService attachmentService, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        RoSearchView(iRoSearchModel, attachmentService, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RoSearchView(final IRoSearchModel viewModel, final AttachmentService attachmentService, final Function1<? super WorkFileSearchItemViewModel, Unit> wfSearchResultHandler, final Function0<Unit> onBackAction, Composer composer, final int i) {
        int i2;
        Composer composer2;
        float fM9424constructorimpl;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(wfSearchResultHandler, "wfSearchResultHandler");
        Intrinsics.checkNotNullParameter(onBackAction, "onBackAction");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1748421421);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RoSearchView)N(viewModel,attachmentService,wfSearchResultHandler,onBackAction)46@2460L16,47@2504L33,49@2610L3,49@2637L7,60@2984L1660,51@2651L1999:RoSearchView.kt#lk97v");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(attachmentService) : composerStartRestartGroup.changedInstance(attachmentService) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(wfSearchResultHandler) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBackAction) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748421421, i2, -1, "com.cccis.cccone.views.common.roSearch.RoSearchView (RoSearchView.kt:45)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getItemSections(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -900764044, "CC(remember):RoSearchView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i3 = Build.VERSION.SDK_INT;
            WindowInsets ime = WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int bottom = ime.getBottom((Density) objConsume);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (i3 >= 35) {
                composerStartRestartGroup.startReplaceGroup(-900753374);
                ComposerKt.sourceInformation(composerStartRestartGroup, "56@2855L7");
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fM9424constructorimpl = ((Density) objConsume2).mo1628toDpu2uoSUM(bottom);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-900751019);
                composerStartRestartGroup.endReplaceGroup();
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            }
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(PaddingKt.m2048paddingqDBjuR0$default(modifierFillMaxSize$default, 0.0f, 0.0f, 0.0f, fM9424constructorimpl, 7, null), null, null, null, null, 0, ColorKt.getPrimaryBg(), 0L, null, ComposableLambdaKt.rememberComposableLambda(105091620, true, new Function3() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RoSearchViewKt.RoSearchView$lambda$3(viewModel, onBackAction, stateCollectAsState, attachmentService, wfSearchResultHandler, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879232, 446);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoSearchViewKt.RoSearchView$lambda$4(viewModel, attachmentService, wfSearchResultHandler, onBackAction, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RoSearchView$lambda$3(IRoSearchModel iRoSearchModel, Function0 function0, State state, AttachmentService attachmentService, Function1 function1, MutableState mutableState, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)62@3010L1624:RoSearchView.kt#lk97v");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(105091620, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchView.<anonymous> (RoSearchView.kt:62)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -9394975, "C63@3076L30,65@3124L39,67@3181L30,69@3271L21,69@3229L1391:RoSearchView.kt#lk97v");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composer, 6);
            RoSearchTopBarKt.RoSearchTopBar(iRoSearchModel, function0, composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -192365362, "C:RoSearchView.kt#lk97v");
            composer.startReplaceGroup(-698941809);
            ComposerKt.sourceInformation(composer, "");
            for (Object obj : RoSearchView$lambda$0(state)) {
                if (obj instanceof NoRepairOrderResultsViewModel) {
                    composer.startReplaceGroup(689704602);
                    ComposerKt.sourceInformation(composer, "73@3490L21");
                    NoSearchResultsViewKt.NoSearchResultsView(composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof RoSearchResultsModel) {
                    composer.startReplaceGroup(689707124);
                    ComposerKt.sourceInformation(composer, "74@3567L79");
                    RoSearchResultsViewKt.RoSearchResultsView((RoSearchResultsModel) obj, attachmentService, function1, composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof RepairOrderQuickSearchModel) {
                    composer.startReplaceGroup(689711608);
                    ComposerKt.sourceInformation(composer, "75@3709L19");
                    QuickSearchViewKt.QuickSearchView((IQuickSearchViewModel) obj, composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof NoRecentResultsViewModel) {
                    composer.startReplaceGroup(689715994);
                    ComposerKt.sourceInformation(composer, "78@3846L21");
                    NoSearchResultsViewKt.NoSearchResultsView(composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof NoSearchResultsFoundViewModel) {
                    composer.startReplaceGroup(689718746);
                    ComposerKt.sourceInformation(composer, "79@3932L21");
                    NoSearchResultsViewKt.NoSearchResultsView(composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof WorkFileSearchListViewModel) {
                    composer.startReplaceGroup(689721716);
                    ComposerKt.sourceInformation(composer, "80@4016L303");
                    ROWorkfileSearchListViewModel rOWorkfileSearchListViewModel = new ROWorkfileSearchListViewModel((WorkFileSearchListViewModel) obj);
                    mutableState.setValue(Boolean.valueOf(rOWorkfileSearchListViewModel.getSearchItems().size() > iRoSearchModel.getSearchTipCountThreshold()));
                    WorkfileSearchListViewKt.WorkfileSearchListView(rOWorkfileSearchListViewModel, attachmentService, composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof QuickSearchViewModel) {
                    composer.startReplaceGroup(689732920);
                    ComposerKt.sourceInformation(composer, "85@4375L19");
                    QuickSearchViewKt.QuickSearchView((IQuickSearchViewModel) obj, composer, 0);
                    composer.endReplaceGroup();
                } else if (obj instanceof TipTileViewModel) {
                    composer.startReplaceGroup(689736676);
                    ComposerKt.sourceInformation(composer, "");
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composer.startReplaceGroup(689737544);
                        ComposerKt.sourceInformation(composer, "88@4519L35");
                        WorkfileSearchResultTipTileViewKt.WorkfileSearchResultTipTileView((TipTileViewModel) obj, composer, 0);
                    } else {
                        composer.startReplaceGroup(-92938979);
                    }
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-92913187);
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
