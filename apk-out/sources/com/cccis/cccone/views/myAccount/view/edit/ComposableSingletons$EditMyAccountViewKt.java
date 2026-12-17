package com.cccis.cccone.views.myAccount.view.edit;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditMyAccountView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$EditMyAccountViewKt {
    public static final ComposableSingletons$EditMyAccountViewKt INSTANCE = new ComposableSingletons$EditMyAccountViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$91462086 = ComposableLambdaKt.composableLambdaInstance(91462086, false, new Function3() { // from class: com.cccis.cccone.views.myAccount.view.edit.ComposableSingletons$EditMyAccountViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$EditMyAccountViewKt.lambda_91462086$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2011366492 = ComposableLambdaKt.composableLambdaInstance(2011366492, false, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.ComposableSingletons$EditMyAccountViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EditMyAccountViewKt.lambda_2011366492$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-914330370, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f146lambda$914330370 = ComposableLambdaKt.composableLambdaInstance(-914330370, false, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.ComposableSingletons$EditMyAccountViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$EditMyAccountViewKt.lambda__914330370$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-914330370$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11096getLambda$914330370$androidApp() {
        return f146lambda$914330370;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2011366492$androidApp() {
        return lambda$2011366492;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$91462086$androidApp() {
        return lambda$91462086;
    }

    static final Unit lambda_91462086$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C148@5453L51:EditMyAccountView.kt#ro58a1");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(91462086, i, -1, "com.cccis.cccone.views.myAccount.view.edit.ComposableSingletons$EditMyAccountViewKt.lambda$91462086.<anonymous> (EditMyAccountView.kt:148)");
            }
            TextKt.m3238Text4IGK_g("SAVE", (Modifier) null, Color.INSTANCE.m6624getWhite0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_2011366492$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C158@5638L327:EditMyAccountView.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2011366492, i, -1, "com.cccis.cccone.views.myAccount.view.edit.ComposableSingletons$EditMyAccountViewKt.lambda$2011366492.<anonymous> (EditMyAccountView.kt:158)");
            }
            TextKt.m3238Text4IGK_g("Edit My Account", PaddingKt.m2043absolutePaddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null), ColorKt.getPrimaryText(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 3120, 120784);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__914330370$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C176@6306L46,172@6104L266:EditMyAccountView.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-914330370, i, -1, "com.cccis.cccone.views.myAccount.view.edit.ComposableSingletons$EditMyAccountViewKt.lambda$-914330370.<anonymous> (EditMyAccountView.kt:172)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(9.0f), Dp.m9424constructorimpl(16.0f)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(ColorFilter.INSTANCE, ColorKt.getMidGrey(), 0, 2, null), composer, Painter.$stable | 1573296, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
