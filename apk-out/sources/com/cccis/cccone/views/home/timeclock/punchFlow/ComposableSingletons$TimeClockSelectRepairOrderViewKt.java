package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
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

/* JADX INFO: compiled from: TimeClockSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeClockSelectRepairOrderViewKt {
    public static final ComposableSingletons$TimeClockSelectRepairOrderViewKt INSTANCE = new ComposableSingletons$TimeClockSelectRepairOrderViewKt();

    /* JADX INFO: renamed from: lambda$-940175574, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f141lambda$940175574 = ComposableLambdaKt.composableLambdaInstance(-940175574, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockSelectRepairOrderViewKt.lambda__940175574$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$613123859 = ComposableLambdaKt.composableLambdaInstance(613123859, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockSelectRepairOrderViewKt.lambda_613123859$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1940448461 = ComposableLambdaKt.composableLambdaInstance(1940448461, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TimeClockSelectRepairOrderViewKt.lambda_1940448461$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-940175574$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11041getLambda$940175574$androidApp() {
        return f141lambda$940175574;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1940448461$androidApp() {
        return lambda$1940448461;
    }

    public final Function2<Composer, Integer, Unit> getLambda$613123859$androidApp() {
        return lambda$613123859;
    }

    static final Unit lambda__940175574$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C155@7041L56,154@7001L268:TimeClockSelectRepairOrderView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-940175574, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectRepairOrderViewKt.lambda$-940175574.<anonymous> (TimeClockSelectRepairOrderView.kt:154)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_back_arrow, composer, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), ColorKt.getGrey46(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_613123859$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C173@7792L44,172@7752L265:TimeClockSelectRepairOrderView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(613123859, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectRepairOrderViewKt.lambda$613123859.<anonymous> (TimeClockSelectRepairOrderView.kt:172)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(TimeClockVinScannerViewKt.vinScanHeaderIconRes(), composer, 0), "Scan ROs", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(25.0f)), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1940448461$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C249@11223L281:TimeClockSelectRepairOrderView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1940448461, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockSelectRepairOrderViewKt.lambda$1940448461.<anonymous> (TimeClockSelectRepairOrderView.kt:249)");
            }
            IconKt.m3745Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Clear", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), ColorKt.getPrimaryText(), composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
