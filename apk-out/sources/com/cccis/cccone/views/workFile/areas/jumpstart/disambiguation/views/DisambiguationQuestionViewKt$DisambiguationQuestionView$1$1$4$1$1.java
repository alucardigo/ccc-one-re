package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views;

import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DisambiguationQuestionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1 implements Function0<Unit> {
    final /* synthetic */ DisambiguationQuestionViewModel $model;

    DisambiguationQuestionViewKt$DisambiguationQuestionView$1$1$4$1$1(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        this.$model = disambiguationQuestionViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DisambiguationViewModel disambiguationViewModel = this.$model.getDisambiguationViewModel();
        if (disambiguationViewModel != null) {
            disambiguationViewModel.prepareGraphicsViewModel(this.$model);
        }
        DisambiguationViewModel disambiguationViewModel2 = this.$model.getDisambiguationViewModel();
        if (disambiguationViewModel2 != null) {
            disambiguationViewModel2.setShouldShowPager(true);
        }
        this.$model.trackQuestionGraphicAnalytics();
    }
}
