package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TLValuationConditionCategoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel", f = "TLValuationConditionCategoryViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {65, 72}, m = "rebuildModel$tlvaluation", n = {"valuationOffice", "zipWhereGaraged", "workfileViewModel", "valuationOffice", "zipWhereGaraged", "workfileViewModel"}, nl = {68, 68}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
final class TLValuationConditionCategoryViewModel$rebuildModel$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TLValuationConditionCategoryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationConditionCategoryViewModel$rebuildModel$1(TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel, Continuation<? super TLValuationConditionCategoryViewModel$rebuildModel$1> continuation) {
        super(continuation);
        this.this$0 = tLValuationConditionCategoryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.rebuildModel$tlvaluation(null, null, this);
    }
}
