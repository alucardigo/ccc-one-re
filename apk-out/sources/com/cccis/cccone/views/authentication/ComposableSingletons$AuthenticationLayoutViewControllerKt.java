package com.cccis.cccone.views.authentication;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.views.environment.EnvironmentPickerViewKt;
import com.cccis.cccone.xrfmobile.authentication.EnvironmentPickerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AuthenticationLayoutViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$AuthenticationLayoutViewControllerKt {
    public static final ComposableSingletons$AuthenticationLayoutViewControllerKt INSTANCE = new ComposableSingletons$AuthenticationLayoutViewControllerKt();
    private static Function2<Composer, Integer, Unit> lambda$906273772 = ComposableLambdaKt.composableLambdaInstance(906273772, false, new Function2() { // from class: com.cccis.cccone.views.authentication.ComposableSingletons$AuthenticationLayoutViewControllerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AuthenticationLayoutViewControllerKt.lambda_906273772$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$906273772$androidApp() {
        return lambda$906273772;
    }

    static final Unit lambda_906273772$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@3362L51:AuthenticationLayoutViewController.kt#wuofqj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(906273772, i, -1, "com.cccis.cccone.views.authentication.ComposableSingletons$AuthenticationLayoutViewControllerKt.lambda$906273772.<anonymous> (AuthenticationLayoutViewController.kt:66)");
            }
            EnvironmentPickerViewKt.EnvironmentPickerView(new EnvironmentPickerViewModel(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
