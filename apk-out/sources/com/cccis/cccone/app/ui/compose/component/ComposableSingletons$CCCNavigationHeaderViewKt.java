package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCNavigationHeaderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$CCCNavigationHeaderViewKt {
    public static final ComposableSingletons$CCCNavigationHeaderViewKt INSTANCE = new ComposableSingletons$CCCNavigationHeaderViewKt();

    /* JADX INFO: renamed from: lambda$-1589848221, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f122lambda$1589848221 = ComposableLambdaKt.composableLambdaInstance(-1589848221, false, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$CCCNavigationHeaderViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CCCNavigationHeaderViewKt.lambda__1589848221$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$598934412 = ComposableLambdaKt.composableLambdaInstance(598934412, false, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$CCCNavigationHeaderViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CCCNavigationHeaderViewKt.lambda_598934412$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1589848221$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10674getLambda$1589848221$androidApp() {
        return f122lambda$1589848221;
    }

    public final Function2<Composer, Integer, Unit> getLambda$598934412$androidApp() {
        return lambda$598934412;
    }

    static final Unit lambda__1589848221$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C54@2350L187:CCCNavigationHeaderView.kt#odpykx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1589848221, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$CCCNavigationHeaderViewKt.lambda$-1589848221.<anonymous> (CCCNavigationHeaderView.kt:54)");
            }
            TextKt.m3238Text4IGK_g("BACK", (Modifier) null, Color.INSTANCE.m6622getTransparent0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_598934412$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@5916L2,145@5663L266:CCCNavigationHeaderView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(598934412, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$CCCNavigationHeaderViewKt.lambda$598934412.<anonymous> (CCCNavigationHeaderView.kt:145)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 50360686, "CC(remember):CCCNavigationHeaderView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$CCCNavigationHeaderViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Insurance Information", false, false, true, true, true, 0.0f, null, (Function0) objRememberedValue, composer, 100887942, 194);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
