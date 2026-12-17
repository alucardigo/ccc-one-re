package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PaysheetTopBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PaysheetTopBarViewKt {
    public static final ComposableSingletons$PaysheetTopBarViewKt INSTANCE = new ComposableSingletons$PaysheetTopBarViewKt();
    private static Function2<Composer, Integer, Unit> lambda$247544385 = ComposableLambdaKt.composableLambdaInstance(247544385, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.ComposableSingletons$PaysheetTopBarViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PaysheetTopBarViewKt.lambda_247544385$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-912612482, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f155lambda$912612482 = ComposableLambdaKt.composableLambdaInstance(-912612482, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.ComposableSingletons$PaysheetTopBarViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PaysheetTopBarViewKt.lambda__912612482$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2070684510, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f154lambda$2070684510 = ComposableLambdaKt.composableLambdaInstance(-2070684510, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.ComposableSingletons$PaysheetTopBarViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PaysheetTopBarViewKt.lambda__2070684510$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-2070684510$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11149getLambda$2070684510$androidApp() {
        return f154lambda$2070684510;
    }

    /* JADX INFO: renamed from: getLambda$-912612482$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11150getLambda$912612482$androidApp() {
        return f155lambda$912612482;
    }

    public final Function2<Composer, Integer, Unit> getLambda$247544385$androidApp() {
        return lambda$247544385;
    }

    static final Unit lambda_247544385$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@4784L19:PaysheetTopBarView.kt#tdvc4k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(247544385, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.ComposableSingletons$PaysheetTopBarViewKt.lambda$247544385.<anonymous> (PaysheetTopBarView.kt:131)");
            }
            PaysheetTopBarViewKt.PayRequestsButton(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__912612482$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@5011L71:PaysheetTopBarView.kt#tdvc4k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-912612482, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.ComposableSingletons$PaysheetTopBarViewKt.lambda$-912612482.<anonymous> (PaysheetTopBarView.kt:140)");
            }
            PaysheetTopBarViewKt.PaysheetTopBarView("Pay History", false, false, composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2070684510$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@5289L68:PaysheetTopBarView.kt#tdvc4k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2070684510, i, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.ComposableSingletons$PaysheetTopBarViewKt.lambda$-2070684510.<anonymous> (PaysheetTopBarView.kt:149)");
            }
            PaysheetTopBarViewKt.PaysheetTopBarView("Worksheet", false, true, composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
