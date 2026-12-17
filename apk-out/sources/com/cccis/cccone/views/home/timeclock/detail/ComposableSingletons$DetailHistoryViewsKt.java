package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailHistoryViews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$DetailHistoryViewsKt {
    public static final ComposableSingletons$DetailHistoryViewsKt INSTANCE = new ComposableSingletons$DetailHistoryViewsKt();

    /* JADX INFO: renamed from: lambda$-1053454967, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f136lambda$1053454967 = ComposableLambdaKt.composableLambdaInstance(-1053454967, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$DetailHistoryViewsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$DetailHistoryViewsKt.lambda__1053454967$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1053454967$androidApp, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m11020getLambda$1053454967$androidApp() {
        return f136lambda$1053454967;
    }

    static final Unit lambda__1053454967$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C374@14685L41:DetailHistoryViews.kt#4ah4c0");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1053454967, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ComposableSingletons$DetailHistoryViewsKt.lambda$-1053454967.<anonymous> (DetailHistoryViews.kt:374)");
            }
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
