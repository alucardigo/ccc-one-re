package com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor;

import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ContractorPayHistoryView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$ContractorPayHistoryViewKt {
    public static final ComposableSingletons$ContractorPayHistoryViewKt INSTANCE = new ComposableSingletons$ContractorPayHistoryViewKt();
    private static Function2<Composer, Integer, Unit> lambda$1607170581 = ComposableLambdaKt.composableLambdaInstance(1607170581, false, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ComposableSingletons$ContractorPayHistoryViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ContractorPayHistoryViewKt.lambda_1607170581$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1607170581$androidApp() {
        return lambda$1607170581;
    }

    static final Unit lambda_1607170581$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3156L50,80@3120L329:ContractorPayHistoryView.kt#iddts0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1607170581, i, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ComposableSingletons$ContractorPayHistoryViewKt.lambda$1607170581.<anonymous> (ContractorPayHistoryView.kt:80)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_cloud_download, composer, 0), "Download", AspectRatioKt.aspectRatio$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), 1.0526316f, false, 2, null), Color.INSTANCE.m6623getUnspecified0d7_KjU(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
