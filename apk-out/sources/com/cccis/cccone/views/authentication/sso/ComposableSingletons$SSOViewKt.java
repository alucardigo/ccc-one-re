package com.cccis.cccone.views.authentication.sso;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SSOView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$SSOViewKt {
    public static final ComposableSingletons$SSOViewKt INSTANCE = new ComposableSingletons$SSOViewKt();

    /* JADX INFO: renamed from: lambda$-807488819, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f131lambda$807488819 = ComposableLambdaKt.composableLambdaInstance(-807488819, false, new Function3() { // from class: com.cccis.cccone.views.authentication.sso.ComposableSingletons$SSOViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SSOViewKt.lambda__807488819$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-807488819$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10974getLambda$807488819$androidApp() {
        return f131lambda$807488819;
    }

    static final Unit lambda__807488819$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C76@3349L53:SSOView.kt#soklbq");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-807488819, i, -1, "com.cccis.cccone.views.authentication.sso.ComposableSingletons$SSOViewKt.lambda$-807488819.<anonymous> (SSOView.kt:76)");
            }
            TextKt.m4297TextNvy7gAk("LOG IN", null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
