package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldRepairOrderSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$FormFieldRepairOrderSearchViewKt {
    public static final ComposableSingletons$FormFieldRepairOrderSearchViewKt INSTANCE = new ComposableSingletons$FormFieldRepairOrderSearchViewKt();
    private static Function2<Composer, Integer, Unit> lambda$855593160 = ComposableLambdaKt.composableLambdaInstance(855593160, false, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$FormFieldRepairOrderSearchViewKt.lambda_855593160$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$855593160$androidApp() {
        return lambda$855593160;
    }

    static final Unit lambda_855593160$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C112@4299L43,97@3734L608:FormFieldRepairOrderSearchView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(855593160, i, -1, "com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldRepairOrderSearchViewKt.lambda$855593160.<anonymous> (FormFieldRepairOrderSearchView.kt:96)");
            }
            FormFieldPropertyViewModel formFieldPropertyViewModel = new FormFieldPropertyViewModel(new FormFieldProperty("RO-1234", "RO-1234", (Object) new RepairOrderDetails(1234L, "RO-1234", (String) null, (Vehicle) null, (String) null, 28, (DefaultConstructorMarker) null), (String) null, "...", false, (Integer) null, (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 127464, (DefaultConstructorMarker) null), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1886292723, "CC(remember):FormFieldRepairOrderSearchView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.ComposableSingletons$FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$FormFieldRepairOrderSearchViewKt.lambda_855593160$lambda$0$0$0((RepairOrderDetails) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView(null, formFieldPropertyViewModel, (Function1) objRememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_855593160$lambda$0$0$0(RepairOrderDetails repairOrderDetails) {
        return Unit.INSTANCE;
    }
}
