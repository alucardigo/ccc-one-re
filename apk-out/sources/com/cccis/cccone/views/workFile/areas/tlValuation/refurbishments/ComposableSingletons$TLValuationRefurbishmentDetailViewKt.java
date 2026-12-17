package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TLValuationRefurbishmentDetailViewKt {
    public static final ComposableSingletons$TLValuationRefurbishmentDetailViewKt INSTANCE = new ComposableSingletons$TLValuationRefurbishmentDetailViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1862303526 = ComposableLambdaKt.composableLambdaInstance(1862303526, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.ComposableSingletons$TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TLValuationRefurbishmentDetailViewKt.lambda_1862303526$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-832604737, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f183lambda$832604737 = ComposableLambdaKt.composableLambdaInstance(-832604737, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.ComposableSingletons$TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TLValuationRefurbishmentDetailViewKt.lambda__832604737$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-832604737$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11409getLambda$832604737$androidApp() {
        return f183lambda$832604737;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1862303526$androidApp() {
        return lambda$1862303526;
    }

    static final Unit lambda_1862303526$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C361@13642L51,360@13610L231,366@13854L39,367@13906L184:TLValuationRefurbishmentDetailView.kt#vluofu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1862303526, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.ComposableSingletons$TLValuationRefurbishmentDetailViewKt.lambda$1862303526.<anonymous> (TLValuationRefurbishmentDetailView.kt:360)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_delete_outlined, composer, 0), "Trash Icon", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), Color.INSTANCE.m6621getRed0d7_KjU(), composer, Painter.$stable | 3504, 0);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer, 6);
            TextKt.m4297TextNvy7gAk("DELETE REFURBISHMENT", null, Color.INSTANCE.m6621getRed0d7_KjU(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__832604737$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C387@14408L104:TLValuationRefurbishmentDetailView.kt#vluofu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-832604737, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.ComposableSingletons$TLValuationRefurbishmentDetailViewKt.lambda$-832604737.<anonymous> (TLValuationRefurbishmentDetailView.kt:387)");
            }
            TextKt.m4297TextNvy7gAk("SAVE", null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
