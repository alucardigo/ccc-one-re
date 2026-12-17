package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldType;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PayChangeFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PayChangeFieldViewKt {
    public static final ComposableSingletons$PayChangeFieldViewKt INSTANCE = new ComposableSingletons$PayChangeFieldViewKt();
    private static Function2<Composer, Integer, Unit> lambda$1525356178 = ComposableLambdaKt.composableLambdaInstance(1525356178, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.ComposableSingletons$PayChangeFieldViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PayChangeFieldViewKt.lambda_1525356178$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1525356178$androidApp() {
        return lambda$1525356178;
    }

    static final Unit lambda_1525356178$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2499L299:PayChangeFieldView.kt#lnd3xl");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1525356178, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.shared.ComposableSingletons$PayChangeFieldViewKt.lambda$1525356178.<anonymous> (PayChangeFieldView.kt:71)");
            }
            PayChangeFieldViewKt.PayChangeFieldView(null, new PayChangeRequestFieldVM(PayChangeRequestFieldType.HOURS, false, false, false, false, null, 32, null), null, null, composer, 0, 13);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
