package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartStartView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$JumpstartStartViewKt {
    public static final ComposableSingletons$JumpstartStartViewKt INSTANCE = new ComposableSingletons$JumpstartStartViewKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1196894048 = ComposableLambdaKt.composableLambdaInstance(1196894048, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.ComposableSingletons$JumpstartStartViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$JumpstartStartViewKt.lambda_1196894048$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1578516775, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f180lambda$1578516775 = ComposableLambdaKt.composableLambdaInstance(-1578516775, false, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.ComposableSingletons$JumpstartStartViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$JumpstartStartViewKt.lambda__1578516775$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1578516775$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11356getLambda$1578516775$androidApp() {
        return f180lambda$1578516775;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1196894048$androidApp() {
        return lambda$1196894048;
    }

    static final Unit lambda_1196894048$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C83@3177L56:JumpstartStartView.kt#embway");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1196894048, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.ComposableSingletons$JumpstartStartViewKt.lambda$1196894048.<anonymous> (JumpstartStartView.kt:83)");
            }
            TextKt.m4297TextNvy7gAk("JUMPSTART", null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24966, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1578516775$lambda$0(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C103@3956L46,102@3926L192:JumpstartStartView.kt#embway");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578516775, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.ComposableSingletons$JumpstartStartViewKt.lambda$-1578516775.<anonymous> (JumpstartStartView.kt:102)");
            }
            String upperCase = StringResources_androidKt.stringResource(R.string.total_loss_title, composer, 0).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.m4297TextNvy7gAk(upperCase, null, ColorKt.getPurple(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
