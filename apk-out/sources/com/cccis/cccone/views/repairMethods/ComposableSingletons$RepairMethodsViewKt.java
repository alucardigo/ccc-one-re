package com.cccis.cccone.views.repairMethods;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RepairMethodsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$RepairMethodsViewKt {
    public static final ComposableSingletons$RepairMethodsViewKt INSTANCE = new ComposableSingletons$RepairMethodsViewKt();

    /* JADX INFO: renamed from: lambda$-267485295, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f169lambda$267485295 = ComposableLambdaKt.composableLambdaInstance(-267485295, false, new Function2() { // from class: com.cccis.cccone.views.repairMethods.ComposableSingletons$RepairMethodsViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RepairMethodsViewKt.lambda__267485295$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-267485295$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11268getLambda$267485295$androidApp() {
        return f169lambda$267485295;
    }

    static final Unit lambda__267485295$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C336@12385L46,332@12183L266:RepairMethodsView.kt#bj9xpk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-267485295, i, -1, "com.cccis.cccone.views.repairMethods.ComposableSingletons$RepairMethodsViewKt.lambda$-267485295.<anonymous> (RepairMethodsView.kt:332)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(9.0f), Dp.m9424constructorimpl(16.0f)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(ColorFilter.INSTANCE, ColorKt.getMidGrey(), 0, 2, null), composer, Painter.$stable | 1573296, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
