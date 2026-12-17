package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TimeCardDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeCardDetailViewKt {
    public static final ComposableSingletons$TimeCardDetailViewKt INSTANCE = new ComposableSingletons$TimeCardDetailViewKt();

    /* JADX INFO: renamed from: lambda$-687777396, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f138lambda$687777396 = ComposableLambdaKt.composableLambdaInstance(-687777396, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$TimeCardDetailViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeCardDetailViewKt.lambda__687777396$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-687777396$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11022getLambda$687777396$androidApp() {
        return f138lambda$687777396;
    }

    static final Unit lambda__687777396$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C388@16460L55,387@16428L235:TimeCardDetailView.kt#4ah4c0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-687777396, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$TimeCardDetailViewKt.lambda$-687777396.<anonymous> (TimeCardDetailView.kt:387)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(DetailHistoryViewsKt.res(TimeCardDetailIcon.Calendar), composer, 0), "Select date", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getMidGrey(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
