package com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VendorSearchBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$VendorSearchBarViewKt {
    public static final ComposableSingletons$VendorSearchBarViewKt INSTANCE = new ComposableSingletons$VendorSearchBarViewKt();

    /* JADX INFO: renamed from: lambda$-1473894186, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f168lambda$1473894186 = ComposableLambdaKt.composableLambdaInstance(-1473894186, false, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.ComposableSingletons$VendorSearchBarViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VendorSearchBarViewKt.lambda__1473894186$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1473894186$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11261getLambda$1473894186$androidApp() {
        return f168lambda$1473894186;
    }

    static final Unit lambda__1473894186$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C153@6275L179:VendorSearchBarView.kt#fvfalt");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1473894186, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.ComposableSingletons$VendorSearchBarViewKt.lambda$-1473894186.<anonymous> (VendorSearchBarView.kt:153)");
            }
            IconKt.m3745Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Clear", (Modifier) null, ColorKt.getMidGrey(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
