package com.cccis.cccone.app.beamer;

import androidx.compose.foundation.layout.RowScope;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerFeedView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$BeamerFeedViewKt {
    public static final ComposableSingletons$BeamerFeedViewKt INSTANCE = new ComposableSingletons$BeamerFeedViewKt();

    /* JADX INFO: renamed from: lambda$-505217607, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f120lambda$505217607 = ComposableLambdaKt.composableLambdaInstance(-505217607, false, new Function3() { // from class: com.cccis.cccone.app.beamer.ComposableSingletons$BeamerFeedViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$BeamerFeedViewKt.lambda__505217607$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-505217607$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10597getLambda$505217607$androidApp() {
        return f120lambda$505217607;
    }

    static final Unit lambda__505217607$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C180@6945L189:BeamerFeedView.kt#jnfo9y");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-505217607, i, -1, "com.cccis.cccone.app.beamer.ComposableSingletons$BeamerFeedViewKt.lambda$-505217607.<anonymous> (BeamerFeedView.kt:180)");
            }
            TextKt.m3238Text4IGK_g("RETRY", (Modifier) null, ColorKt.getPrimaryBlue(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
