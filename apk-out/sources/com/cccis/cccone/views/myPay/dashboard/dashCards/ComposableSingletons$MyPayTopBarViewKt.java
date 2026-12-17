package com.cccis.cccone.views.myPay.dashboard.dashCards;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MyPayTopBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$MyPayTopBarViewKt {
    public static final ComposableSingletons$MyPayTopBarViewKt INSTANCE = new ComposableSingletons$MyPayTopBarViewKt();

    /* JADX INFO: renamed from: lambda$-76395495, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f147lambda$76395495 = ComposableLambdaKt.composableLambdaInstance(-76395495, false, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.ComposableSingletons$MyPayTopBarViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MyPayTopBarViewKt.lambda__76395495$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1098262463 = ComposableLambdaKt.composableLambdaInstance(1098262463, false, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.ComposableSingletons$MyPayTopBarViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MyPayTopBarViewKt.lambda_1098262463$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-76395495$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11119getLambda$76395495$androidApp() {
        return f147lambda$76395495;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1098262463$androidApp() {
        return lambda$1098262463;
    }

    static final Unit lambda__76395495$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1541L318:MyPayTopBarView.kt#2fsww8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-76395495, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.ComposableSingletons$MyPayTopBarViewKt.lambda$-76395495.<anonymous> (MyPayTopBarView.kt:40)");
            }
            TextKt.m3238Text4IGK_g("My Pay", PaddingKt.m2043absolutePaddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null), ColorKt.getPrimaryText(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 3120, 120784);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1098262463$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@3226L39:MyPayTopBarView.kt#2fsww8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1098262463, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.ComposableSingletons$MyPayTopBarViewKt.lambda$1098262463.<anonymous> (MyPayTopBarView.kt:93)");
            }
            MyPayTopBarViewKt.MyPayTopBarView(null, true, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
