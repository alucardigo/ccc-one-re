package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TimePickerDialogDefaults;
import androidx.compose.material3.TimePickerDisplayMode;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormFieldTimeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$FormFieldTimeViewKt {
    public static final ComposableSingletons$FormFieldTimeViewKt INSTANCE = new ComposableSingletons$FormFieldTimeViewKt();

    /* JADX INFO: renamed from: lambda$-1731812751, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f128lambda$1731812751 = ComposableLambdaKt.composableLambdaInstance(-1731812751, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldTimeViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$FormFieldTimeViewKt.lambda__1731812751$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1797176565 = ComposableLambdaKt.composableLambdaInstance(1797176565, false, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldTimeViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$FormFieldTimeViewKt.lambda_1797176565$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2133495944, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f129lambda$2133495944 = ComposableLambdaKt.composableLambdaInstance(-2133495944, false, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldTimeViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$FormFieldTimeViewKt.lambda__2133495944$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1731812751$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10721getLambda$1731812751$androidApp() {
        return f128lambda$1731812751;
    }

    /* JADX INFO: renamed from: getLambda$-2133495944$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10722getLambda$2133495944$androidApp() {
        return f129lambda$2133495944;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1797176565$androidApp() {
        return lambda$1797176565;
    }

    static final Unit lambda_1797176565$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@4768L49:FormFieldTimeView.kt#4no5a7");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1797176565, i, -1, "com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldTimeViewKt.lambda$1797176565.<anonymous> (FormFieldTimeView.kt:115)");
            }
            TimePickerDialogDefaults.INSTANCE.m4324TitlepK_nZyw(TimePickerDisplayMode.INSTANCE.m4336getPickerONbchU(), null, composer, TimePickerDialogDefaults.$stable << 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1731812751$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C131@5503L10:FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1731812751, i, -1, "com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldTimeViewKt.lambda$-1731812751.<anonymous> (FormFieldTimeView.kt:131)");
            }
            TextKt.m4297TextNvy7gAk("OK", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2133495944$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:FormFieldTimeView.kt#4no5a7");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2133495944, i, -1, "com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldTimeViewKt.lambda$-2133495944.<anonymous> (FormFieldTimeView.kt:140)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
