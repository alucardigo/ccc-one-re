package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RoSearchTopBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$RoSearchTopBarKt {
    public static final ComposableSingletons$RoSearchTopBarKt INSTANCE = new ComposableSingletons$RoSearchTopBarKt();

    /* JADX INFO: renamed from: lambda$-137189150, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f152lambda$137189150 = ComposableLambdaKt.composableLambdaInstance(-137189150, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$RoSearchTopBarKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RoSearchTopBarKt.lambda__137189150$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$827209319 = ComposableLambdaKt.composableLambdaInstance(827209319, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$RoSearchTopBarKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RoSearchTopBarKt.lambda_827209319$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-137189150$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11145getLambda$137189150$androidApp() {
        return f152lambda$137189150;
    }

    public final Function2<Composer, Integer, Unit> getLambda$827209319$androidApp() {
        return lambda$827209319;
    }

    static final Unit lambda__137189150$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3211L178:RoSearchTopBar.kt#3f9bg7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-137189150, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$RoSearchTopBarKt.lambda$-137189150.<anonymous> (RoSearchTopBar.kt:78)");
            }
            IconKt.m3745Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, ColorKt.getMidGrey(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_827209319$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@5073L179:RoSearchTopBar.kt#3f9bg7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(827209319, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch.ComposableSingletons$RoSearchTopBarKt.lambda$827209319.<anonymous> (RoSearchTopBar.kt:123)");
            }
            IconKt.m3745Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Clear", (Modifier) null, ColorKt.getMidGrey(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
