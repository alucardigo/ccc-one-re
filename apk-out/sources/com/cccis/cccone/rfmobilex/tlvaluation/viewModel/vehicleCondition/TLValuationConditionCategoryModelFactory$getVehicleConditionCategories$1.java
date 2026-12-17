package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TLValuationConditionCategoryModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModelFactory", f = "TLValuationConditionCategoryModelFactory.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {87, 92, 96}, m = "getVehicleConditionCategories$tlvaluation", n = {"valuationOfficeConfig", "lossDate", "stateCode", "vehicleYear", "request", "resetConditions", "isReadOnly", "notesRequiredBasedOnState", "valuationOfficeConfig", "lossDate", "stateCode", "vehicleYear", "request", "conditionSettings", "defaultDescription", "overallDescription", "resetConditions", "isReadOnly", "notesRequiredBasedOnState", "valuationOfficeConfig", "lossDate", "stateCode", "vehicleYear", "request", "conditionSettings", "defaultDescription", "overallDescription", "resetConditions", "isReadOnly", "notesRequiredBasedOnState"}, nl = {88, 93, 91}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "I$0"}, v = 2)
final class TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TLValuationConditionCategoryModelFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1(TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory, Continuation<? super TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1> continuation) {
        super(continuation);
        this.this$0 = tLValuationConditionCategoryModelFactory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getVehicleConditionCategories$tlvaluation(null, false, false, this);
    }
}
