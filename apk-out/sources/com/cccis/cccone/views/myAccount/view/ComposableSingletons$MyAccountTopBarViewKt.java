package com.cccis.cccone.views.myAccount.view;

import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MyAccountTopBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$MyAccountTopBarViewKt {
    public static final ComposableSingletons$MyAccountTopBarViewKt INSTANCE = new ComposableSingletons$MyAccountTopBarViewKt();
    private static Function2<Composer, Integer, Unit> lambda$45961137 = ComposableLambdaKt.composableLambdaInstance(45961137, false, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.ComposableSingletons$MyAccountTopBarViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MyAccountTopBarViewKt.lambda_45961137$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1532832812 = ComposableLambdaKt.composableLambdaInstance(1532832812, false, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.ComposableSingletons$MyAccountTopBarViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MyAccountTopBarViewKt.lambda_1532832812$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1532832812$androidApp() {
        return lambda$1532832812;
    }

    public final Function2<Composer, Integer, Unit> getLambda$45961137$androidApp() {
        return lambda$45961137;
    }

    static final Unit lambda_45961137$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1378L322:MyAccountTopBarView.kt#qsb34h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(45961137, i, -1, "com.cccis.cccone.views.myAccount.view.ComposableSingletons$MyAccountTopBarViewKt.lambda$45961137.<anonymous> (MyAccountTopBarView.kt:37)");
            }
            TextKt.m3238Text4IGK_g("My Account", PaddingKt.m2043absolutePaddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null), ColorKt.getPrimaryText(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 3120, 120784);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1532832812$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2434L17:MyAccountTopBarView.kt#qsb34h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1532832812, i, -1, "com.cccis.cccone.views.myAccount.view.ComposableSingletons$MyAccountTopBarViewKt.lambda$1532832812.<anonymous> (MyAccountTopBarView.kt:72)");
            }
            MyAccountTopBarViewKt.MyAccountTopBar(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
