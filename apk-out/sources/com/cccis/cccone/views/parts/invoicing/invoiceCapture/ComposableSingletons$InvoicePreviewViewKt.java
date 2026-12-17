package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoicePreviewView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$InvoicePreviewViewKt {
    public static final ComposableSingletons$InvoicePreviewViewKt INSTANCE = new ComposableSingletons$InvoicePreviewViewKt();

    /* JADX INFO: renamed from: lambda$-155129311, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f158lambda$155129311 = ComposableLambdaKt.composableLambdaInstance(-155129311, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.ComposableSingletons$InvoicePreviewViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$InvoicePreviewViewKt.lambda__155129311$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-155129311$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11203getLambda$155129311$androidApp() {
        return f158lambda$155129311;
    }

    static final Unit lambda__155129311$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C116@5091L83:InvoicePreviewView.kt#uvjdtk");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-155129311, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.ComposableSingletons$InvoicePreviewViewKt.lambda$-155129311.<anonymous> (InvoicePreviewView.kt:116)");
            }
            TextKt.m4297TextNvy7gAk(ChecklistActions.Complete, null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
