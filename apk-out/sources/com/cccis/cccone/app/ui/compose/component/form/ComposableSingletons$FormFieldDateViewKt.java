package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormFieldDateView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$FormFieldDateViewKt {
    public static final ComposableSingletons$FormFieldDateViewKt INSTANCE = new ComposableSingletons$FormFieldDateViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$850310767 = ComposableLambdaKt.composableLambdaInstance(850310767, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldDateViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$FormFieldDateViewKt.lambda_850310767$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1831061549 = ComposableLambdaKt.composableLambdaInstance(1831061549, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldDateViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$FormFieldDateViewKt.lambda_1831061549$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1831061549$androidApp() {
        return lambda$1831061549;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$850310767$androidApp() {
        return lambda$850310767;
    }

    static final Unit lambda_850310767$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C128@5281L10:FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(850310767, i, -1, "com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldDateViewKt.lambda$850310767.<anonymous> (FormFieldDateView.kt:128)");
            }
            TextKt.m4297TextNvy7gAk("OK", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1831061549$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C136@5554L14:FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1831061549, i, -1, "com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldDateViewKt.lambda$1831061549.<anonymous> (FormFieldDateView.kt:136)");
            }
            TextKt.m4297TextNvy7gAk("Cancel", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
