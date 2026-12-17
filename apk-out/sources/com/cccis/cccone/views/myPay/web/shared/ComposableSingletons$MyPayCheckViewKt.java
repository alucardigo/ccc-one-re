package com.cccis.cccone.views.myPay.web.shared;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayCheckView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$MyPayCheckViewKt {
    public static final ComposableSingletons$MyPayCheckViewKt INSTANCE = new ComposableSingletons$MyPayCheckViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1710896213 = ComposableLambdaKt.composableLambdaInstance(1710896213, false, new Function3() { // from class: com.cccis.cccone.views.myPay.web.shared.ComposableSingletons$MyPayCheckViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MyPayCheckViewKt.lambda_1710896213$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1433463628 = ComposableLambdaKt.composableLambdaInstance(1433463628, false, new Function3() { // from class: com.cccis.cccone.views.myPay.web.shared.ComposableSingletons$MyPayCheckViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MyPayCheckViewKt.lambda_1433463628$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1433463628$androidApp() {
        return lambda$1433463628;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1710896213$androidApp() {
        return lambda$1710896213;
    }

    static final Unit lambda_1710896213$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C173@6950L249:MyPayCheckView.kt#e2buem");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1710896213, i, -1, "com.cccis.cccone.views.myPay.web.shared.ComposableSingletons$MyPayCheckViewKt.lambda$1710896213.<anonymous> (MyPayCheckView.kt:173)");
            }
            TextKt.m4297TextNvy7gAk("RETRY", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1433463628$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C186@7474L254:MyPayCheckView.kt#e2buem");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1433463628, i, -1, "com.cccis.cccone.views.myPay.web.shared.ComposableSingletons$MyPayCheckViewKt.lambda$1433463628.<anonymous> (MyPayCheckView.kt:186)");
            }
            TextKt.m4297TextNvy7gAk("MY ACCOUNT", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
