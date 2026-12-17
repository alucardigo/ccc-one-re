package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.views.home.home_main.quickSearch.IQuickSearchViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"QuickSearchView", "", "viewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/IQuickSearchViewModel;", "(Lcom/cccis/cccone/views/home/home_main/quickSearch/IQuickSearchViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class QuickSearchViewKt {
    static final Unit QuickSearchView$lambda$1(IQuickSearchViewModel iQuickSearchViewModel, int i, Composer composer, int i2) {
        QuickSearchView(iQuickSearchViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void QuickSearchView(final IQuickSearchViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1500522377);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(QuickSearchView)N(viewModel)17@740L27,18@774L225,14@584L415:QuickSearchView.kt#3f9bg7");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1500522377, i2, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.QuickSearchView (QuickSearchView.kt:13)");
            }
            CardKt.Card(PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(10.0f)), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), null, CardDefaults.INSTANCE.m3372elevatedCardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-194525115, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.QuickSearchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return QuickSearchViewKt.QuickSearchView$lambda$0(viewModel, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 20);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.QuickSearchViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickSearchViewKt.QuickSearchView$lambda$1(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit QuickSearchView$lambda$0(final IQuickSearchViewModel iQuickSearchViewModel, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C19@784L30,*22@922L60,22@868L115:QuickSearchView.kt#3f9bg7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-194525115, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.QuickSearchView.<anonymous> (QuickSearchView.kt:19)");
            }
            ListHeaderViewKt.ListHeaderView("QUICK SEARCH", composer, 6);
            for (final QuickSearchItemViewModel quickSearchItemViewModel : iQuickSearchViewModel.getItems()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 75224678, "CC(remember):QuickSearchView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(iQuickSearchViewModel) | composer.changedInstance(quickSearchItemViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.QuickSearchViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return QuickSearchViewKt.QuickSearchView$lambda$0$0$0$0(iQuickSearchViewModel, quickSearchItemViewModel);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                QuickSearchItemViewKt.QuickSearchItemView(quickSearchItemViewModel, ClickableKt.m1490clickableoSLSa3U$default(companion, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickSearchView$lambda$0$0$0$0(IQuickSearchViewModel iQuickSearchViewModel, QuickSearchItemViewModel quickSearchItemViewModel) {
        iQuickSearchViewModel.onItemSelected(quickSearchItemViewModel);
        return Unit.INSTANCE;
    }
}
