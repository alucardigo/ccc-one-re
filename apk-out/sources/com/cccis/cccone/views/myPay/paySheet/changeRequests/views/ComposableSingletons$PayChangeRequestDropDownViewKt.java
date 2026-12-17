package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestDropDownFieldVM;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldType;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PayChangeRequestDropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PayChangeRequestDropDownViewKt {
    public static final ComposableSingletons$PayChangeRequestDropDownViewKt INSTANCE = new ComposableSingletons$PayChangeRequestDropDownViewKt();
    private static Function2<Composer, Integer, Unit> lambda$2065222839 = ComposableLambdaKt.composableLambdaInstance(2065222839, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PayChangeRequestDropDownViewKt.lambda_2065222839$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-380013997, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f149lambda$380013997 = ComposableLambdaKt.composableLambdaInstance(-380013997, false, new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PayChangeRequestDropDownViewKt.lambda__380013997$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-380013997$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11134getLambda$380013997$androidApp() {
        return f149lambda$380013997;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2065222839$androidApp() {
        return lambda$2065222839;
    }

    static final Unit lambda_2065222839$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2024L79:PayChangeRequestDropDownView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065222839, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestDropDownViewKt.lambda$2065222839.<anonymous> (PayChangeRequestDropDownView.kt:57)");
            }
            PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView(new PayChangeRequestDropDownFieldVM(null, true, false, false, false, null, null, 125, null), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__380013997$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@2619L2,69@2332L314:PayChangeRequestDropDownView.kt#waqws");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-380013997, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestDropDownViewKt.lambda$-380013997.<anonymous> (PayChangeRequestDropDownView.kt:69)");
            }
            PayChangeRequestFieldType payChangeRequestFieldType = PayChangeRequestFieldType.REQUEST_TYPE;
            ComposerKt.sourceInformationMarkerStart(composer, -121221451, "CC(remember):PayChangeRequestDropDownView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.ComposableSingletons$PayChangeRequestDropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PayChangeRequestDropDownViewKt.PayChangeRequestDropDownView(new PayChangeRequestDropDownFieldVM(payChangeRequestFieldType, true, true, false, false, null, new BottomSheetPickerItem(0L, "Selected Item", (Function0) objRememberedValue), 56, null), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
