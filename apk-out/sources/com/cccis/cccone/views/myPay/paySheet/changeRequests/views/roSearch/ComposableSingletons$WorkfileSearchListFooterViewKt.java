package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WorkfileSearchListFooterView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$WorkfileSearchListFooterViewKt {
    public static final ComposableSingletons$WorkfileSearchListFooterViewKt INSTANCE = new ComposableSingletons$WorkfileSearchListFooterViewKt();

    /* JADX INFO: renamed from: lambda$-1077110663, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f153lambda$1077110663 = ComposableLambdaKt.composableLambdaInstance(-1077110663, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$WorkfileSearchListFooterViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$WorkfileSearchListFooterViewKt.lambda__1077110663$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1077110663$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11146getLambda$1077110663$androidApp() {
        return f153lambda$1077110663;
    }

    static final Unit lambda__1077110663$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C26@726L30:WorkfileSearchListFooterView.kt#3f9bg7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1077110663, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$WorkfileSearchListFooterViewKt.lambda$-1077110663.<anonymous> (WorkfileSearchListFooterView.kt:26)");
            }
            WorkfileSearchListFooterViewKt.WorkfileSearchListFooterView(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
