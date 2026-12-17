package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TextBoxView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TextBoxViewKt {
    public static final ComposableSingletons$TextBoxViewKt INSTANCE = new ComposableSingletons$TextBoxViewKt();
    private static Function3<Dp, Composer, Integer, Unit> lambda$657041104 = ComposableLambdaKt.composableLambdaInstance(657041104, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$TextBoxViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TextBoxViewKt.lambda_657041104$lambda$0((Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1967291839 = ComposableLambdaKt.composableLambdaInstance(1967291839, false, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$TextBoxViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TextBoxViewKt.lambda_1967291839$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1967291839$androidApp() {
        return lambda$1967291839;
    }

    public final Function3<Dp, Composer, Integer, Unit> getLambda$657041104$androidApp() {
        return lambda$657041104;
    }

    static final Unit lambda_1967291839$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C346@12543L235:TextBoxView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1967291839, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$TextBoxViewKt.lambda$1967291839.<anonymous> (TextBoxView.kt:346)");
            }
            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, "TextView", null, null, false, true, false, false, null, 0L, 0L, null, null, false, lambda$657041104, null, null, composer, 114822144, 1572864, 458295);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_657041104$lambda$0(Dp dp, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp)352@12730L24:TextBoxView.kt#odpykx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(657041104, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$TextBoxViewKt.lambda$657041104.<anonymous> (TextBoxView.kt:352)");
            }
            TextKt.m4297TextNvy7gAk("Select...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
