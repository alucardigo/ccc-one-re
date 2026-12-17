package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartLoadingViewKt;
import com.google.accompanist.insets.WindowInsetsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$JumpstartActivityKt {
    public static final ComposableSingletons$JumpstartActivityKt INSTANCE = new ComposableSingletons$JumpstartActivityKt();

    /* JADX INFO: renamed from: lambda$-1040908751, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f172lambda$1040908751 = ComposableLambdaKt.composableLambdaInstance(-1040908751, false, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$JumpstartActivityKt.lambda__1040908751$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1915446987 = ComposableLambdaKt.composableLambdaInstance(1915446987, false, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$JumpstartActivityKt.lambda_1915446987$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1040908751$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11325getLambda$1040908751$androidApp() {
        return f172lambda$1040908751;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1915446987$androidApp() {
        return lambda$1915446987;
    }

    static final Unit lambda_1915446987$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C760@36608L100:JumpstartActivity.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1915446987, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartActivityKt.lambda$1915446987.<anonymous> (JumpstartActivity.kt:760)");
            }
            WindowInsetsKt.ProvideWindowInsets(false, false, f172lambda$1040908751, composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1040908751$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C761@36696L2,761@36642L56:JumpstartActivity.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1040908751, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartActivityKt.lambda$-1040908751.<anonymous> (JumpstartActivity.kt:761)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 414072435, "CC(remember):JumpstartActivity.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.ComposableSingletons$JumpstartActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartLoadingViewKt.JumpstartLoadingView("Getting parts data...", null, (Function0) objRememberedValue, composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
