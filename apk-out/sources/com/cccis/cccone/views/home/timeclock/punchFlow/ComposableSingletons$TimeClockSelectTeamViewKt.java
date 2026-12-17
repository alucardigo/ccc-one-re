package com.cccis.cccone.views.home.timeclock.punchFlow;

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

/* JADX INFO: compiled from: TimeClockSelectTeamView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeClockSelectTeamViewKt {
    public static final ComposableSingletons$TimeClockSelectTeamViewKt INSTANCE = new ComposableSingletons$TimeClockSelectTeamViewKt();

    /* JADX INFO: renamed from: lambda$-1004003423, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f142lambda$1004003423 = ComposableLambdaKt.composableLambdaInstance(-1004003423, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectTeamViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockSelectTeamViewKt.lambda__1004003423$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1004003423$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11042getLambda$1004003423$androidApp() {
        return f142lambda$1004003423;
    }

    static final Unit lambda__1004003423$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C118@5058L51,117@5026L223:TimeClockSelectTeamView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1004003423, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectTeamViewKt.lambda$-1004003423.<anonymous> (TimeClockSelectTeamView.kt:117)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_back_arrow, composer, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), ColorKt.getGrey46(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
