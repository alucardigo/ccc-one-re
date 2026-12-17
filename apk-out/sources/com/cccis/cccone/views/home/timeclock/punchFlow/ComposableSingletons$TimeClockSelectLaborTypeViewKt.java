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

/* JADX INFO: compiled from: TimeClockSelectLaborTypeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeClockSelectLaborTypeViewKt {
    public static final ComposableSingletons$TimeClockSelectLaborTypeViewKt INSTANCE = new ComposableSingletons$TimeClockSelectLaborTypeViewKt();
    private static Function2<Composer, Integer, Unit> lambda$1197811303 = ComposableLambdaKt.composableLambdaInstance(1197811303, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectLaborTypeViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockSelectLaborTypeViewKt.lambda_1197811303$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-972302114, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f140lambda$972302114 = ComposableLambdaKt.composableLambdaInstance(-972302114, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectLaborTypeViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockSelectLaborTypeViewKt.lambda__972302114$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-972302114$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11040getLambda$972302114$androidApp() {
        return f140lambda$972302114;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1197811303$androidApp() {
        return lambda$1197811303;
    }

    static final Unit lambda_1197811303$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@3946L56,85@3910L248:TimeClockSelectLaborTypeView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1197811303, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectLaborTypeViewKt.lambda$1197811303.<anonymous> (TimeClockSelectLaborTypeView.kt:85)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_back_arrow, composer, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), ColorKt.getGrey46(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__972302114$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C101@4566L44,100@4530L245:TimeClockSelectLaborTypeView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-972302114, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectLaborTypeViewKt.lambda$-972302114.<anonymous> (TimeClockSelectLaborTypeView.kt:100)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(TimeClockVinScannerViewKt.vinScanHeaderIconRes(), composer, 0), "Scan ROs", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
