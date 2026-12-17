package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: QuickNavEditItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class QuickNavEditItemViewKt$QuickNavEditItemView$1$1$4$1 implements Function0<Unit> {
    final /* synthetic */ State<Boolean> $isItemFavorited$delegate;
    final /* synthetic */ QuickNavEditItemViewModel $viewModel;

    QuickNavEditItemViewKt$QuickNavEditItemView$1$1$4$1(QuickNavEditItemViewModel quickNavEditItemViewModel, State<Boolean> state) {
        this.$viewModel = quickNavEditItemViewModel;
        this.$isItemFavorited$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$viewModel.updateIsFavoriteState(!QuickNavEditItemViewKt.QuickNavEditItemView$lambda$0(this.$isItemFavorited$delegate));
    }
}
