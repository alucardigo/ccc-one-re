package com.cccis.cccone.app.async;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReauthAwareBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.async.ReauthAwareBlock$retryManager$1$1", f = "ReauthAwareBlock.kt", i = {}, l = {42, 42}, m = "invokeSuspend", n = {}, nl = {42, 43}, s = {}, v = 2)
final class ReauthAwareBlock$retryManager$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReauthAwareBlock<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReauthAwareBlock$retryManager$1$1(ReauthAwareBlock<T> reauthAwareBlock, Continuation<? super ReauthAwareBlock$retryManager$1$1> continuation) {
        super(2, continuation);
        this.this$0 = reauthAwareBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReauthAwareBlock$retryManager$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReauthAwareBlock$retryManager$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r5 == r0) goto L15;
     */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L12:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2f
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            com.cccis.cccone.app.async.ReauthAwareBlock<T> r5 = r4.this$0
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r4.label = r3
            java.lang.Object r5 = r5.onReauthAsync(r1)
            if (r5 != r0) goto L2f
            goto L3c
        L2f:
            kotlinx.coroutines.Deferred r5 = (kotlinx.coroutines.Deferred) r5
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r4.label = r2
            java.lang.Object r5 = r5.await(r1)
            if (r5 != r0) goto L3d
        L3c:
            return r0
        L3d:
            com.cccis.cccone.app.async.ReauthAwareBlock<T> r4 = r4.this$0
            com.cccis.cccone.app.async.IResult r5 = (com.cccis.cccone.app.async.IResult) r5
            kotlinx.coroutines.CompletableDeferred r4 = r4.getReauthDeferred()
            if (r4 == 0) goto L4e
            boolean r4 = r4.complete(r5)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
        L4e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.async.ReauthAwareBlock$retryManager$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
