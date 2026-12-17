package com.cccis.cccone.views.home.timeclock.content;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedOutContentModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedOutContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InactiveClockedOutContentView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$InactiveClockedOutContentViewKt {
    public static final ComposableSingletons$InactiveClockedOutContentViewKt INSTANCE = new ComposableSingletons$InactiveClockedOutContentViewKt();
    private static Function2<Composer, Integer, Unit> lambda$626542272 = ComposableLambdaKt.composableLambdaInstance(626542272, false, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.ComposableSingletons$InactiveClockedOutContentViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$InactiveClockedOutContentViewKt.lambda_626542272$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$626542272$androidApp() {
        return lambda$626542272;
    }

    static final Unit lambda_626542272$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@3782L2,100@3825L2,90@3401L437:InactiveClockedOutContentView.kt#j2e5ja");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(626542272, i, -1, "com.cccis.cccone.views.home.timeclock.content.ComposableSingletons$InactiveClockedOutContentViewKt.lambda$626542272.<anonymous> (InactiveClockedOutContentView.kt:90)");
            }
            ClockedOutContentModel clockedOutContentModel = new ClockedOutContentModel("inactive", "ClockedOut", "0h 0m  0s", "Mon, Jul 6  9:41 AM");
            ComposerKt.sourceInformationMarkerStart(composer, 811714466, "CC(remember):InactiveClockedOutContentView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.content.ComposableSingletons$InactiveClockedOutContentViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$InactiveClockedOutContentViewKt.lambda_626542272$lambda$0$0$0((ITimeClockContentBaseModel) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClockedOutContentViewModel clockedOutContentViewModel = new ClockedOutContentViewModel(clockedOutContentModel, (Function1) objRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 811715842, "CC(remember):InactiveClockedOutContentView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.content.ComposableSingletons$InactiveClockedOutContentViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InactiveClockedOutContentViewKt.InactiveClockedOutContentView(clockedOutContentViewModel, (Function0) objRememberedValue2, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_626542272$lambda$0$0$0(ITimeClockContentBaseModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
