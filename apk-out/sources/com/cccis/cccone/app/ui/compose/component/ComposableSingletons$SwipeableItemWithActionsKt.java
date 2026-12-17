package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwipeableItemWithActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$SwipeableItemWithActionsKt {
    public static final ComposableSingletons$SwipeableItemWithActionsKt INSTANCE = new ComposableSingletons$SwipeableItemWithActionsKt();

    /* JADX INFO: renamed from: lambda$-373188721, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f127lambda$373188721 = ComposableLambdaKt.composableLambdaInstance(-373188721, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$SwipeableItemWithActionsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SwipeableItemWithActionsKt.lambda__373188721$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<Modifier, Composer, Integer, Unit> lambda$1880334484 = ComposableLambdaKt.composableLambdaInstance(1880334484, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$SwipeableItemWithActionsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SwipeableItemWithActionsKt.lambda_1880334484$lambda$0((Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-373188721$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10679getLambda$373188721$androidApp() {
        return f127lambda$373188721;
    }

    public final Function3<Modifier, Composer, Integer, Unit> getLambda$1880334484$androidApp() {
        return lambda$1880334484;
    }

    static final Unit lambda__373188721$lambda$0(RowScope SwipeableItemWithActions, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SwipeableItemWithActions, "$this$SwipeableItemWithActions");
        ComposerKt.sourceInformation(composer, "C138@4861L32:SwipeableItemWithActions.kt#odpykx");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-373188721, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$SwipeableItemWithActionsKt.lambda$-373188721.<anonymous> (SwipeableItemWithActions.kt:138)");
            }
            SwipeableItemWithActionsKt.ActionsContent(CollectionsKt.listOf((Object[]) new String[]{"A", "B"}), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1880334484$lambda$0(Modifier it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)142@4969L33:SwipeableItemWithActions.kt#odpykx");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1880334484, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$SwipeableItemWithActionsKt.lambda$1880334484.<anonymous> (SwipeableItemWithActions.kt:142)");
            }
            SwipeableItemWithActionsKt.RowContent(CollectionsKt.listOf((Object[]) new String[]{"X", "Y", "Z"}), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
