package com.cccis.cccone.services.workfile;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EstimateController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.services.workfile.EstimateController$getEstimate$2$1$1", f = "EstimateController.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, nl = {78}, s = {}, v = 2)
final class EstimateController$getEstimate$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EstimateController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EstimateController$getEstimate$2$1$1(EstimateController estimateController, Continuation<? super EstimateController$getEstimate$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = estimateController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EstimateController$getEstimate$2$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EstimateController$getEstimate$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EstimateResult estimateResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.this$0.service.getEstimateAsync(this.this$0.workfileId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            estimateResult = (EstimateResult) obj;
        } catch (Exception e) {
            estimateResult = new EstimateResult(null, EstimateError.INSTANCE.processError(e), 1, null);
        }
        EstimateController estimateController = this.this$0;
        estimateController.executeContinuations(estimateController.handleServiceResult(estimateResult));
        return Unit.INSTANCE;
    }
}
