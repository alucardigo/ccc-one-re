package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ExpandableCardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$ExpandableCardViewKt {
    public static final ComposableSingletons$ExpandableCardViewKt INSTANCE = new ComposableSingletons$ExpandableCardViewKt();
    private static Function2<Composer, Integer, Unit> lambda$1040445929 = ComposableLambdaKt.composableLambdaInstance(1040445929, false, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ComposableSingletons$ExpandableCardViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ExpandableCardViewKt.lambda_1040445929$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1040445929$androidApp() {
        return lambda$1040445929;
    }

    static final Unit lambda_1040445929$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@2833L481:ExpandableCardView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040445929, i, -1, "com.cccis.cccone.app.ui.compose.component.ComposableSingletons$ExpandableCardViewKt.lambda$1040445929.<anonymous> (ExpandableCardView.kt:88)");
            }
            TextKt.m3238Text4IGK_g("adfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjd fadfa;df;lkasjdf", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
