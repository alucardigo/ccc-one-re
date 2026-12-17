package com.cccis.cccone.views.workFile.areas.jumpstart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1", f = "JumpstartActivity.kt", i = {}, l = {275, 277}, m = "invokeSuspend", n = {}, nl = {277, 279}, s = {}, v = 2)
final class JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Exception $ex;
    int label;
    final /* synthetic */ JumpstartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1(Exception exc, JumpstartActivity jumpstartActivity, Continuation<? super JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1> continuation) {
        super(2, continuation);
        this.$ex = exc;
        this.this$0 = jumpstartActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1(this.$ex, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r12.this$0, false, true, null, false, r12, 13, null) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r12.this$0, false, false, null, false, r12, 15, null) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5e
        L1b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Exception r13 = r12.$ex
            java.lang.String r13 = r13.getMessage()
            if (r13 == 0) goto L49
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.String r1 = "ERR-1211"
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r4 = 0
            r5 = 0
            boolean r13 = kotlin.text.StringsKt.contains$default(r13, r1, r4, r2, r5)
            if (r13 != r3) goto L49
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity r4 = r12.this$0
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.label = r3
            r5 = 0
            r6 = 1
            r7 = 0
            r8 = 0
            r10 = 13
            r11 = 0
            java.lang.Object r12 = com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L5e
            goto L5d
        L49:
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity r1 = r12.this$0
            r6 = r12
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r12.label = r2
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 15
            r8 = 0
            java.lang.Object r12 = com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r12 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
