package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeCardDatePicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TimeCardDatePickerKt {
    public static final ComposableSingletons$TimeCardDatePickerKt INSTANCE = new ComposableSingletons$TimeCardDatePickerKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1529732788 = ComposableLambdaKt.composableLambdaInstance(1529732788, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$TimeCardDatePickerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TimeCardDatePickerKt.lambda_1529732788$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1349329981, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f137lambda$1349329981 = ComposableLambdaKt.composableLambdaInstance(-1349329981, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$TimeCardDatePickerKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TimeCardDatePickerKt.lambda__1349329981$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1349329981$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11021getLambda$1349329981$androidApp() {
        return f137lambda$1349329981;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1529732788$androidApp() {
        return lambda$1529732788;
    }

    static final Unit lambda_1529732788$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C53@2200L10:TimeCardDatePicker.kt#4ah4c0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1529732788, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$TimeCardDatePickerKt.lambda$1529732788.<anonymous> (TimeCardDatePicker.kt:53)");
            }
            TextKt.m4297TextNvy7gAk("OK", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1349329981$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C60@2409L35:TimeCardDatePicker.kt#4ah4c0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1349329981, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$TimeCardDatePickerKt.lambda$-1349329981.<anonymous> (TimeCardDatePicker.kt:60)");
            }
            TextKt.m4297TextNvy7gAk("Cancel", null, ColorKt.getPrimaryBlue(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
