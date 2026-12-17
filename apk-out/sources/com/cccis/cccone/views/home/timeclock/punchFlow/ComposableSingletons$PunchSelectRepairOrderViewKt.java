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

/* JADX INFO: compiled from: PunchSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PunchSelectRepairOrderViewKt {
    public static final ComposableSingletons$PunchSelectRepairOrderViewKt INSTANCE = new ComposableSingletons$PunchSelectRepairOrderViewKt();

    /* JADX INFO: renamed from: lambda$-225367251, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f139lambda$225367251 = ComposableLambdaKt.composableLambdaInstance(-225367251, false, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$PunchSelectRepairOrderViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PunchSelectRepairOrderViewKt.lambda__225367251$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-225367251$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11039getLambda$225367251$androidApp() {
        return f139lambda$225367251;
    }

    static final Unit lambda__225367251$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C64@2918L56,63@2882L251,69@3150L39,70@3206L51:PunchSelectRepairOrderView.kt#7hypj7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-225367251, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.ComposableSingletons$PunchSelectRepairOrderViewKt.lambda$-225367251.<anonymous> (PunchSelectRepairOrderView.kt:63)");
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
