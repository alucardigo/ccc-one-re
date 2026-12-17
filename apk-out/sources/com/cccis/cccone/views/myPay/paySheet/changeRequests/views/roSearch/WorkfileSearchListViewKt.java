package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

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
import com.cccis.cccone.views.myPay.paySheet.PaysheetActivityKt;
import com.cccis.cccone.views.myPay.paySheet.PaysheetContext;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingFormFieldROVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchListView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"WorkfileSearchListView", "", "viewModel", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/views/roSearch/ROWorkfileSearchListViewModel;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/views/roSearch/ROWorkfileSearchListViewModel;Lcom/cccis/cccone/services/attachment/AttachmentService;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchListViewKt {
    static final Unit WorkfileSearchListView$lambda$1(ROWorkfileSearchListViewModel rOWorkfileSearchListViewModel, AttachmentService attachmentService, int i, Composer composer, int i2) {
        WorkfileSearchListView(rOWorkfileSearchListViewModel, attachmentService, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WorkfileSearchListView(final ROWorkfileSearchListViewModel viewModel, final AttachmentService attachmentService, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1474130527);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfileSearchListView)N(viewModel,attachmentService)20@871L7,21@922L7,26@1091L27,27@1125L446,23@935L636:WorkfileSearchListView.kt#3f9bg7");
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
                ComposerKt.traceEventStart(-1474130527, i2, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListView (WorkfileSearchListView.kt:19)");
            }
            ProvidableCompositionLocal<PaysheetContext> localPaysheetContext = PaysheetActivityKt.getLocalPaysheetContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localPaysheetContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PaysheetContext paysheetContext = (PaysheetContext) objConsume;
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume2;
            CardKt.Card(PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(10.0f)), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), null, CardDefaults.INSTANCE.m3372elevatedCardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-1006495889, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return WorkfileSearchListViewKt.WorkfileSearchListView$lambda$0(viewModel, attachmentService, paysheetContext, navHostController, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 20);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileSearchListViewKt.WorkfileSearchListView$lambda$1(viewModel, attachmentService, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit WorkfileSearchListView$lambda$0(ROWorkfileSearchListViewModel rOWorkfileSearchListViewModel, AttachmentService attachmentService, final PaysheetContext paysheetContext, final NavHostController navHostController, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C28@1135L63,37@1535L30:WorkfileSearchListView.kt#3f9bg7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1006495889, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListView.<anonymous> (WorkfileSearchListView.kt:28)");
            }
            ListHeaderViewKt.ListHeaderView(rOWorkfileSearchListViewModel.getWorkfileListViewModel().getSearchLabelText(), composer, 0);
            composer.startReplaceGroup(-874904074);
            ComposerKt.sourceInformation(composer, "*31@1340L174,31@1258L257");
            for (final WorkFileSearchItemViewModel workFileSearchItemViewModel : rOWorkfileSearchListViewModel.getSearchItems()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 415839576, "CC(remember):WorkfileSearchListView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(paysheetContext) | composer.changedInstance(workFileSearchItemViewModel) | composer.changedInstance(navHostController);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.WorkfileSearchListViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileSearchListViewKt.WorkfileSearchListView$lambda$0$0$0$0(paysheetContext, workFileSearchItemViewModel, navHostController);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                WorkfileSearchResultItemViewKt.WorkfileSearchResultItemView(workFileSearchItemViewModel, attachmentService, ClickableKt.m1490clickableoSLSa3U$default(companion, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0, 0);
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
    public static final Unit WorkfileSearchListView$lambda$0$0$0$0(PaysheetContext paysheetContext, WorkFileSearchItemViewModel workFileSearchItemViewModel, NavHostController navHostController) {
        PayChangeRequestViewModel changeRequestVM;
        PayChangeMissingFormFieldROVM payChangeMissingFormFieldROVM;
        PaysheetViewModel paySheetVM = paysheetContext.getPaySheetVM();
        if (paySheetVM != null && (changeRequestVM = paySheetVM.getChangeRequestVM()) != null && (payChangeMissingFormFieldROVM = changeRequestVM.getPayChangeMissingFormFieldROVM()) != null) {
            payChangeMissingFormFieldROVM.getSearchedRO(workFileSearchItemViewModel);
        }
        LocalNavControllerKt.popStackOrFinish(navHostController);
        return Unit.INSTANCE;
    }
}
