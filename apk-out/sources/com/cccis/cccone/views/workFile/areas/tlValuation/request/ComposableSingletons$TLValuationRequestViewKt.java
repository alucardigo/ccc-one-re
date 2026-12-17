package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRequestView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TLValuationRequestViewKt {
    public static final ComposableSingletons$TLValuationRequestViewKt INSTANCE = new ComposableSingletons$TLValuationRequestViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1885829644 = ComposableLambdaKt.composableLambdaInstance(1885829644, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.ComposableSingletons$TLValuationRequestViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TLValuationRequestViewKt.lambda_1885829644$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1885829644$androidApp() {
        return lambda$1885829644;
    }

    static final Unit lambda_1885829644$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C166@7858L144:TLValuationRequestView.kt#jgilq6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1885829644, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.ComposableSingletons$TLValuationRequestViewKt.lambda$1885829644.<anonymous> (TLValuationRequestView.kt:166)");
            }
            TextKt.m4297TextNvy7gAk("SUBMIT REQUEST", null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
