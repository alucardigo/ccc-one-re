package com.cccis.cccone.views.common.roSearch;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RoSearchTopBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$RoSearchTopBarKt {
    public static final ComposableSingletons$RoSearchTopBarKt INSTANCE = new ComposableSingletons$RoSearchTopBarKt();
    private static Function2<Composer, Integer, Unit> lambda$702752818 = ComposableLambdaKt.composableLambdaInstance(702752818, false, new Function2() { // from class: com.cccis.cccone.views.common.roSearch.ComposableSingletons$RoSearchTopBarKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RoSearchTopBarKt.lambda_702752818$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-754467017, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f132lambda$754467017 = ComposableLambdaKt.composableLambdaInstance(-754467017, false, new Function2() { // from class: com.cccis.cccone.views.common.roSearch.ComposableSingletons$RoSearchTopBarKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RoSearchTopBarKt.lambda__754467017$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-754467017$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10977getLambda$754467017$androidApp() {
        return f132lambda$754467017;
    }

    public final Function2<Composer, Integer, Unit> getLambda$702752818$androidApp() {
        return lambda$702752818;
    }

    static final Unit lambda_702752818$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3286L41,79@3174L256:RoSearchTopBar.kt#lk97v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(702752818, i, -1, "com.cccis.cccone.views.common.roSearch.ComposableSingletons$RoSearchTopBarKt.lambda$702752818.<anonymous> (RoSearchTopBar.kt:79)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer, 0), "Back", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(7.0f), Dp.m9424constructorimpl(12.0f)), ColorKt.getMidGrey(), composer, Painter.$stable | 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__754467017$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C135@5451L179:RoSearchTopBar.kt#lk97v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-754467017, i, -1, "com.cccis.cccone.views.common.roSearch.ComposableSingletons$RoSearchTopBarKt.lambda$-754467017.<anonymous> (RoSearchTopBar.kt:135)");
            }
            IconKt.m3745Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Clear", (Modifier) null, ColorKt.getMidGrey(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
