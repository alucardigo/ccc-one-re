package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockVinScannerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeClockVinScannerViewKt {
    public static final ComposableSingletons$TimeClockVinScannerViewKt INSTANCE = new ComposableSingletons$TimeClockVinScannerViewKt();

    /* JADX INFO: renamed from: lambda$-329581197, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f143lambda$329581197 = ComposableLambdaKt.composableLambdaInstance(-329581197, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockVinScannerViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TimeClockVinScannerViewKt.lambda__329581197$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2143196394 = ComposableLambdaKt.composableLambdaInstance(2143196394, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockVinScannerViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TimeClockVinScannerViewKt.lambda_2143196394$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-329581197$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11043getLambda$329581197$androidApp() {
        return f143lambda$329581197;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2143196394$androidApp() {
        return lambda$2143196394;
    }

    static final Unit lambda__329581197$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C463@20176L56,462@20140L251,468@20408L39,469@20464L51:TimeClockVinScannerView.kt#7hypj7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-329581197, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockVinScannerViewKt.lambda$-329581197.<anonymous> (TimeClockVinScannerView.kt:462)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_back_arrow, composer, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer, 6);
            TextKt.m4297TextNvy7gAk("Back", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_2143196394$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C479@20884L83:TimeClockVinScannerView.kt#7hypj7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2143196394, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$TimeClockVinScannerViewKt.lambda$2143196394.<anonymous> (TimeClockVinScannerView.kt:479)");
            }
            TextKt.m4297TextNvy7gAk("Done", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
