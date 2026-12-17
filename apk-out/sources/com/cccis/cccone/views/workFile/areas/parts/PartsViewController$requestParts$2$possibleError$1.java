package com.cccis.cccone.views.workFile.areas.parts;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PartsViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsOrEstimateError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewController$requestParts$2$possibleError$1", f = "PartsViewController.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class PartsViewController$requestParts$2$possibleError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PartsOrEstimateError>, Object> {
    int label;
    final /* synthetic */ PartsViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PartsViewController$requestParts$2$possibleError$1(PartsViewController partsViewController, Continuation<? super PartsViewController$requestParts$2$possibleError$1> continuation) {
        super(2, continuation);
        this.this$0 = partsViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PartsViewController$requestParts$2$possibleError$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PartsOrEstimateError> continuation) {
        return ((PartsViewController$requestParts$2$possibleError$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object objLoadParts = this.this$0.getViewModel().loadParts(this);
        return objLoadParts == coroutine_suspended ? coroutine_suspended : objLoadParts;
    }
}
