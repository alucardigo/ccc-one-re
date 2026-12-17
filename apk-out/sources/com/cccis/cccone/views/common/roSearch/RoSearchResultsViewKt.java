package com.cccis.cccone.views.common.roSearch;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavHostController;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ListHeaderViewKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListFooterViewKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchResultItemViewKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoSearchResultsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"RoSearchResultsView", "", "viewModel", "Lcom/cccis/cccone/views/common/roSearch/RoSearchResultsModel;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "onItemClick", "Lkotlin/Function1;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "(Lcom/cccis/cccone/views/common/roSearch/RoSearchResultsModel;Lcom/cccis/cccone/services/attachment/AttachmentService;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RoSearchResultsViewKt {
    static final Unit RoSearchResultsView$lambda$1(RoSearchResultsModel roSearchResultsModel, AttachmentService attachmentService, Function1 function1, int i, Composer composer, int i2) {
        RoSearchResultsView(roSearchResultsModel, attachmentService, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RoSearchResultsView(final RoSearchResultsModel viewModel, final AttachmentService attachmentService, final Function1<? super WorkFileSearchItemViewModel, Unit> onItemClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1220897540);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RoSearchResultsView)N(viewModel,attachmentService,onItemClick)24@1205L7,29@1374L27,30@1408L477,26@1218L667:RoSearchResultsView.kt#lk97v");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(attachmentService) : composerStartRestartGroup.changedInstance(attachmentService) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onItemClick) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1220897540, i2, -1, "com.cccis.cccone.views.common.roSearch.RoSearchResultsView (RoSearchResultsView.kt:23)");
            }
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            CardKt.Card(PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(10.0f)), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), null, CardDefaults.INSTANCE.m3372elevatedCardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-1972964790, true, new Function3() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchResultsViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RoSearchResultsViewKt.RoSearchResultsView$lambda$0(viewModel, attachmentService, onItemClick, navHostController, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 20);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchResultsViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoSearchResultsViewKt.RoSearchResultsView$lambda$1(viewModel, attachmentService, onItemClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RoSearchResultsView$lambda$0(RoSearchResultsModel roSearchResultsModel, AttachmentService attachmentService, final Function1 function1, final NavHostController navHostController, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C31@1418L38,42@1849L30:RoSearchResultsView.kt#lk97v");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1972964790, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchResultsView.<anonymous> (RoSearchResultsView.kt:31)");
            }
            ListHeaderViewKt.ListHeaderView(roSearchResultsModel.getResultsLabel(), composer, 0);
            composer.startReplaceGroup(-1938582743);
            ComposerKt.sourceInformation(composer, "");
            for (final WorkFileSearchItemViewModel workFileSearchItemViewModel : roSearchResultsModel.getSearchItems()) {
                String repairOrderNumber = workFileSearchItemViewModel.searchResult.getRepairOrderNumber();
                if (repairOrderNumber != null && repairOrderNumber.length() > 0) {
                    composer.startReplaceGroup(725509918);
                    ComposerKt.sourceInformation(composer, "35@1706L108,35@1624L191");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1777708687, "CC(remember):RoSearchResultsView.kt#9igjgp");
                    boolean zChanged = composer.changed(function1) | composer.changedInstance(workFileSearchItemViewModel) | composer.changedInstance(navHostController);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchResultsViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RoSearchResultsViewKt.RoSearchResultsView$lambda$0$0$0$0(function1, workFileSearchItemViewModel, navHostController);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    WorkfileSearchResultItemViewKt.WorkfileSearchResultItemView(workFileSearchItemViewModel, attachmentService, ClickableKt.m1490clickableoSLSa3U$default(companion, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(725724221);
                    composer.endReplaceGroup();
                }
            }
            composer.endReplaceGroup();
            WorkfileSearchListFooterViewKt.WorkfileSearchListFooterView(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoSearchResultsView$lambda$0$0$0$0(Function1 function1, WorkFileSearchItemViewModel workFileSearchItemViewModel, NavHostController navHostController) {
        function1.invoke(workFileSearchItemViewModel);
        LocalNavControllerKt.popStackOrFinish(navHostController);
        return Unit.INSTANCE;
    }
}
