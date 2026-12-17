package com.cccis.cccone.views.parts.invoicing.invoiceDetail;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$InvoiceDetailViewKt {
    public static final ComposableSingletons$InvoiceDetailViewKt INSTANCE = new ComposableSingletons$InvoiceDetailViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1042856334 = ComposableLambdaKt.composableLambdaInstance(1042856334, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.ComposableSingletons$InvoiceDetailViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$InvoiceDetailViewKt.lambda_1042856334$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1042856334$androidApp() {
        return lambda$1042856334;
    }

    static final Unit lambda_1042856334$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C141@6919L83:InvoiceDetailView.kt#2r1ey9");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1042856334, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.ComposableSingletons$InvoiceDetailViewKt.lambda$1042856334.<anonymous> (InvoiceDetailView.kt:141)");
            }
            TextKt.m4297TextNvy7gAk("NEXT", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
