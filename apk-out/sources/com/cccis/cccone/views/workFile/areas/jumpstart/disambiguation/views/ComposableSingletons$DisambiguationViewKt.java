package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DisambiguationView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$DisambiguationViewKt {
    public static final ComposableSingletons$DisambiguationViewKt INSTANCE = new ComposableSingletons$DisambiguationViewKt();
    private static Function2<Composer, Integer, Unit> lambda$1676974317 = ComposableLambdaKt.composableLambdaInstance(1676974317, false, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.ComposableSingletons$DisambiguationViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$DisambiguationViewKt.lambda_1676974317$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1676974317$androidApp() {
        return lambda$1676974317;
    }

    static final Unit lambda_1676974317$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:DisambiguationView.kt#gj3k0k");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1676974317, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.ComposableSingletons$DisambiguationViewKt.lambda$1676974317.<anonymous> (DisambiguationView.kt:102)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
