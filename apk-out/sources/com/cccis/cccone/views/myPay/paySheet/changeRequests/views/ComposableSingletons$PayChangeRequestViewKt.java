package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.foundation.layout.RowScope;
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
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PayChangeRequestViewKt {
    public static final ComposableSingletons$PayChangeRequestViewKt INSTANCE = new ComposableSingletons$PayChangeRequestViewKt();

    /* JADX INFO: renamed from: lambda$-680861122, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f151lambda$680861122 = ComposableLambdaKt.composableLambdaInstance(-680861122, false, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PayChangeRequestViewKt.lambda__680861122$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-680861122$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11136getLambda$680861122$androidApp() {
        return f151lambda$680861122;
    }

    static final Unit lambda__680861122$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C244@10080L74:PayChangeRequestView.kt#waqws");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-680861122, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestViewKt.lambda$-680861122.<anonymous> (PayChangeRequestView.kt:244)");
            }
            TextKt.m3238Text4IGK_g("SUBMIT REQUEST", (Modifier) null, 0L, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
