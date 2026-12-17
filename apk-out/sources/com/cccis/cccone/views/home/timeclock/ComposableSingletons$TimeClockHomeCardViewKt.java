package com.cccis.cccone.views.home.timeclock;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TimeClockHomeCardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeClockHomeCardViewKt {
    public static final ComposableSingletons$TimeClockHomeCardViewKt INSTANCE = new ComposableSingletons$TimeClockHomeCardViewKt();

    /* JADX INFO: renamed from: lambda$-2086277464, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f135lambda$2086277464 = ComposableLambdaKt.composableLambdaInstance(-2086277464, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.ComposableSingletons$TimeClockHomeCardViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockHomeCardViewKt.lambda__2086277464$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-2086277464$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11001getLambda$2086277464$androidApp() {
        return f135lambda$2086277464;
    }

    static final Unit lambda__2086277464$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C276@12593L40,275@12553L265:TimeClockHomeCardView.kt#wxjvgx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2086277464, i, -1, "com.cccis.cccone.views.home.timeclock.ComposableSingletons$TimeClockHomeCardViewKt.lambda$-2086277464.<anonymous> (TimeClockHomeCardView.kt:275)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_more, composer, 0), "Time card details", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), ColorKt.getGrey46(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
