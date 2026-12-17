package com.cccis.cccone.app.beamer;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$BeamerAnnouncementsViewControllerKt {
    public static final ComposableSingletons$BeamerAnnouncementsViewControllerKt INSTANCE = new ComposableSingletons$BeamerAnnouncementsViewControllerKt();

    /* JADX INFO: renamed from: lambda$-1904578908, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f119lambda$1904578908 = ComposableLambdaKt.composableLambdaInstance(-1904578908, false, new Function2() { // from class: com.cccis.cccone.app.beamer.ComposableSingletons$BeamerAnnouncementsViewControllerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BeamerAnnouncementsViewControllerKt.lambda__1904578908$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1904578908$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10596getLambda$1904578908$androidApp() {
        return f119lambda$1904578908;
    }

    static final Unit lambda__1904578908$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@2465L54:BeamerAnnouncementsViewController.kt#jnfo9y");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1904578908, i, -1, "com.cccis.cccone.app.beamer.ComposableSingletons$BeamerAnnouncementsViewControllerKt.lambda$-1904578908.<anonymous> (BeamerAnnouncementsViewController.kt:70)");
            }
            SpacerKt.Spacer(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
