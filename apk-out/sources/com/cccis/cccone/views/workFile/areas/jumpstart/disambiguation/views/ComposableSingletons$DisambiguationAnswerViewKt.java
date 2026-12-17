package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.p002domainobjects.jumpstart.AiRecommendation;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationAnswer;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationAnswerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationAnswerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$DisambiguationAnswerViewKt {
    public static final ComposableSingletons$DisambiguationAnswerViewKt INSTANCE = new ComposableSingletons$DisambiguationAnswerViewKt();

    /* JADX INFO: renamed from: lambda$-305177346, reason: not valid java name */
    private static Function3<FlowRowScope, Composer, Integer, Unit> f176lambda$305177346 = ComposableLambdaKt.composableLambdaInstance(-305177346, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.ComposableSingletons$DisambiguationAnswerViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$DisambiguationAnswerViewKt.lambda__305177346$lambda$0((FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-305177346$androidApp, reason: not valid java name */
    public final Function3<FlowRowScope, Composer, Integer, Unit> m11350getLambda$305177346$androidApp() {
        return f176lambda$305177346;
    }

    static final Unit lambda__305177346$lambda$0(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C60@2304L285,69@2598L222,77@2829L205,85@3043L226:DisambiguationAnswerView.kt#gj3k0k");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-305177346, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.ComposableSingletons$DisambiguationAnswerViewKt.lambda$-305177346.<anonymous> (DisambiguationAnswerView.kt:60)");
            }
            DisambiguationAnswerViewKt.DisambiguationAnswerView(new DisambiguationAnswerViewModel(new DisambiguationAnswer("w/o auto park w/o tow hook", "0", null, null, null, new AiRecommendation(true, null, null, 6, null), null, 92, null), null, false, 6, null), composer, 0);
            DisambiguationAnswerViewKt.DisambiguationAnswerView(new DisambiguationAnswerViewModel(new DisambiguationAnswer("w/o auto park w/o tow hook", "0", null, null, null, null, null, 124, null), null, false, 6, null), composer, 0);
            DisambiguationAnswerViewKt.DisambiguationAnswerView(new DisambiguationAnswerViewModel(new DisambiguationAnswer("jet black", "0", null, null, null, null, null, 124, null), null, false, 6, null), composer, 0);
            DisambiguationAnswerViewKt.DisambiguationAnswerView(new DisambiguationAnswerViewModel(new DisambiguationAnswer("w auto park", "0", null, null, null, null, null, 124, null), null, true, 2, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
