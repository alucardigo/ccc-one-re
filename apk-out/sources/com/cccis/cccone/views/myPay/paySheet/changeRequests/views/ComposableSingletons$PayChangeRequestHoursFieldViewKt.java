package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldType;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.LaborHoursViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PayChangeRequestHoursFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PayChangeRequestHoursFieldViewKt {
    public static final ComposableSingletons$PayChangeRequestHoursFieldViewKt INSTANCE = new ComposableSingletons$PayChangeRequestHoursFieldViewKt();

    /* JADX INFO: renamed from: lambda$-444930656, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f150lambda$444930656 = ComposableLambdaKt.composableLambdaInstance(-444930656, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestHoursFieldViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PayChangeRequestHoursFieldViewKt.lambda__444930656$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-444930656$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11135getLambda$444930656$androidApp() {
        return f150lambda$444930656;
    }

    static final Unit lambda__444930656$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@1445L276:PayChangeRequestHoursFieldView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-444930656, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestHoursFieldViewKt.lambda$-444930656.<anonymous> (PayChangeRequestHoursFieldView.kt:46)");
            }
            PayChangeRequestHoursFieldViewKt.HoursFieldView(new PayChangeRequestHoursFieldVM(PayChangeRequestFieldType.HOURS, true, false, false, false, null, 40, null), new LaborHoursViewModel(), null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
