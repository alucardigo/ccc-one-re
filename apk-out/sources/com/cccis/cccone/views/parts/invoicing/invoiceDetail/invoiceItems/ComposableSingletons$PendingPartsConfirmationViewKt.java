package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingPartsConfirmationView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PendingPartsConfirmationViewKt {
    public static final ComposableSingletons$PendingPartsConfirmationViewKt INSTANCE = new ComposableSingletons$PendingPartsConfirmationViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$912481923 = ComposableLambdaKt.composableLambdaInstance(912481923, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.ComposableSingletons$PendingPartsConfirmationViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PendingPartsConfirmationViewKt.lambda_912481923$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$912481923$androidApp() {
        return lambda$912481923;
    }

    static final Unit lambda_912481923$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C69@2430L172:PendingPartsConfirmationView.kt#eka61e");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(912481923, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.ComposableSingletons$PendingPartsConfirmationViewKt.lambda$912481923.<anonymous> (PendingPartsConfirmationView.kt:69)");
            }
            TextKt.m4297TextNvy7gAk("FINISH", null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
