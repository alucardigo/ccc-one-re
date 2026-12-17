package com.cccis.cccone.views.myPay.web.checkIntro;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckIntroView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$CheckIntroViewKt {
    public static final ComposableSingletons$CheckIntroViewKt INSTANCE = new ComposableSingletons$CheckIntroViewKt();

    /* JADX INFO: renamed from: lambda$-742102926, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f156lambda$742102926 = ComposableLambdaKt.composableLambdaInstance(-742102926, false, new Function3() { // from class: com.cccis.cccone.views.myPay.web.checkIntro.ComposableSingletons$CheckIntroViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CheckIntroViewKt.lambda__742102926$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1001097434 = ComposableLambdaKt.composableLambdaInstance(1001097434, false, new Function2() { // from class: com.cccis.cccone.views.myPay.web.checkIntro.ComposableSingletons$CheckIntroViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckIntroViewKt.lambda_1001097434$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-742102926$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11169getLambda$742102926$androidApp() {
        return f156lambda$742102926;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1001097434$androidApp() {
        return lambda$1001097434;
    }

    static final Unit lambda__742102926$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C254@9503L153:CheckIntroView.kt#4yyzg3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742102926, i, -1, "com.cccis.cccone.views.myPay.web.checkIntro.ComposableSingletons$CheckIntroViewKt.lambda$-742102926.<anonymous> (CheckIntroView.kt:254)");
            }
            TextKt.m3238Text4IGK_g("CONTINUE", (Modifier) null, 0L, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1001097434$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C331@12307L48,327@12088L289:CheckIntroView.kt#4yyzg3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1001097434, i, -1, "com.cccis.cccone.views.myPay.web.checkIntro.ComposableSingletons$CheckIntroViewKt.lambda$1001097434.<anonymous> (CheckIntroView.kt:327)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_account_info, composer, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(20.0f)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(ColorFilter.INSTANCE, ColorKt.getMidGrey(), 0, 2, null), composer, Painter.$stable | 1573296, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
