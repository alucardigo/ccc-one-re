package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingROVM;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MissingRODropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$MissingRODropDownViewKt {
    public static final ComposableSingletons$MissingRODropDownViewKt INSTANCE = new ComposableSingletons$MissingRODropDownViewKt();

    /* JADX INFO: renamed from: lambda$-1043396137, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f148lambda$1043396137 = ComposableLambdaKt.composableLambdaInstance(-1043396137, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$MissingRODropDownViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MissingRODropDownViewKt.lambda__1043396137$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1043396137$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11133getLambda$1043396137$androidApp() {
        return f148lambda$1043396137;
    }

    static final Unit lambda__1043396137$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@2670L61:MissingRODropDownView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1043396137, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$MissingRODropDownViewKt.lambda$-1043396137.<anonymous> (MissingRODropDownView.kt:75)");
            }
            MissingRODropDownViewKt.MissingRODropDownView(new PayChangeMissingROVM(null, true, false, false, false, null, 61, null), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
