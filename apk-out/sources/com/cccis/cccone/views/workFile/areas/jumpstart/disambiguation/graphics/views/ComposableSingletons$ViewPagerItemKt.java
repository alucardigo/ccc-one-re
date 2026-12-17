package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewPagerItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$ViewPagerItemKt {
    public static final ComposableSingletons$ViewPagerItemKt INSTANCE = new ComposableSingletons$ViewPagerItemKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1885704929 = ComposableLambdaKt.composableLambdaInstance(1885704929, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.ComposableSingletons$ViewPagerItemKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$ViewPagerItemKt.lambda_1885704929$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$506227882 = ComposableLambdaKt.composableLambdaInstance(506227882, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.ComposableSingletons$ViewPagerItemKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$ViewPagerItemKt.lambda_506227882$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1885704929$androidApp() {
        return lambda$1885704929;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$506227882$androidApp() {
        return lambda$506227882;
    }

    static final Unit lambda_1885704929$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C78@3166L209:ViewPagerItem.kt#kj1k6r");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1885704929, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.ComposableSingletons$ViewPagerItemKt.lambda$1885704929.<anonymous> (ViewPagerItem.kt:78)");
            }
            TextKt.m4297TextNvy7gAk("RETRY", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_506227882$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C115@4118L226:ViewPagerItem.kt#kj1k6r");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(506227882, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.ComposableSingletons$ViewPagerItemKt.lambda$506227882.<anonymous> (ViewPagerItem.kt:115)");
            }
            TextKt.m4297TextNvy7gAk("RETRY", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(0.0f), 0.0f, 0.0f, 13, null), ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597878, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
