package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PunchSelectWorkfileView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PunchSelectWorkfileViewKt {
    public static final ComposableSingletons$PunchSelectWorkfileViewKt INSTANCE = new ComposableSingletons$PunchSelectWorkfileViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$592375935 = ComposableLambdaKt.composableLambdaInstance(592375935, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$PunchSelectWorkfileViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PunchSelectWorkfileViewKt.lambda_592375935$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$592375935$androidApp() {
        return lambda$592375935;
    }

    static final Unit lambda_592375935$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C78@3515L56,77@3479L251,83@3747L39,84@3803L51:PunchSelectWorkfileView.kt#7hypj7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(592375935, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$PunchSelectWorkfileViewKt.lambda$592375935.<anonymous> (PunchSelectWorkfileView.kt:77)");
            }
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_back_arrow, composer, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), ColorKt.getPrimaryBlue(), composer, Painter.$stable | 3504, 0);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer, 6);
            TextKt.m3238Text4IGK_g("Back", (Modifier) null, ColorKt.getPrimaryBlue(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
