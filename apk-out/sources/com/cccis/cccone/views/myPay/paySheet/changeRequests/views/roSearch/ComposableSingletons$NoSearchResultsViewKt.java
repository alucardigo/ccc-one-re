package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NoSearchResultsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$NoSearchResultsViewKt {
    public static final ComposableSingletons$NoSearchResultsViewKt INSTANCE = new ComposableSingletons$NoSearchResultsViewKt();
    private static Function2<Composer, Integer, Unit> lambda$2071847452 = ComposableLambdaKt.composableLambdaInstance(2071847452, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$NoSearchResultsViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$NoSearchResultsViewKt.lambda_2071847452$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2071847452$androidApp() {
        return lambda$2071847452;
    }

    static final Unit lambda_2071847452$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@1812L21:NoSearchResultsView.kt#3f9bg7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2071847452, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$NoSearchResultsViewKt.lambda$2071847452.<anonymous> (NoSearchResultsView.kt:58)");
            }
            NoSearchResultsViewKt.NoSearchResultsView(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
