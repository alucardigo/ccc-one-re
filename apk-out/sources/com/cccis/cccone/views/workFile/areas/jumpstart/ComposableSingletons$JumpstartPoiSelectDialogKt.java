package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartPoiSelectDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$JumpstartPoiSelectDialogKt {
    public static final ComposableSingletons$JumpstartPoiSelectDialogKt INSTANCE = new ComposableSingletons$JumpstartPoiSelectDialogKt();

    /* JADX INFO: renamed from: lambda$-425241022, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f173lambda$425241022 = ComposableLambdaKt.composableLambdaInstance(-425241022, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$JumpstartPoiSelectDialogKt.lambda__425241022$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-86737852, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f174lambda$86737852 = ComposableLambdaKt.composableLambdaInstance(-86737852, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$JumpstartPoiSelectDialogKt.lambda__86737852$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-425241022$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11326getLambda$425241022$androidApp() {
        return f173lambda$425241022;
    }

    /* JADX INFO: renamed from: getLambda$-86737852$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11327getLambda$86737852$androidApp() {
        return f174lambda$86737852;
    }

    static final Unit lambda__425241022$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C86@3702L14:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-425241022, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartPoiSelectDialogKt.lambda$-425241022.<anonymous> (JumpstartPoiSelectDialog.kt:86)");
            }
            TextKt.m4297TextNvy7gAk("CANCEL", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__86737852$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C107@4640L10:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-86737852, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartPoiSelectDialogKt.lambda$-86737852.<anonymous> (JumpstartPoiSelectDialog.kt:107)");
            }
            TextKt.m4297TextNvy7gAk("OK", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
