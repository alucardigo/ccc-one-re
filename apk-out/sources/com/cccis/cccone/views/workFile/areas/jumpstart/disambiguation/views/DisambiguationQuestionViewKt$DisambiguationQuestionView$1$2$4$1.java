package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationAnswerViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationQuestionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$4$1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ DisambiguationQuestionViewModel $model;

    DisambiguationQuestionViewKt$DisambiguationQuestionView$1$2$4$1(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        this.$model = disambiguationQuestionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*207@8417L36:DisambiguationQuestionView.kt#gj3k0k");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-687325301, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationQuestionView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DisambiguationQuestionView.kt:206)");
        }
        Iterator<T> it = this.$model.getAnswers().iterator();
        while (it.hasNext()) {
            DisambiguationAnswerViewKt.DisambiguationAnswerView((DisambiguationAnswerViewModel) it.next(), composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
