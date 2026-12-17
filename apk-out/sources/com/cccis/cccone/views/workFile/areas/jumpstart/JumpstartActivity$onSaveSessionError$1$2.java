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
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onSaveSessionError$1$2", f = "JumpstartActivity.kt", i = {}, l = {563, 564}, m = "invokeSuspend", n = {}, nl = {564, 565}, s = {}, v = 2)
final class JumpstartActivity$onSaveSessionError$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $estimateReady;
    final /* synthetic */ boolean $overrideLock;
    int label;
    final /* synthetic */ JumpstartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JumpstartActivity$onSaveSessionError$1$2(JumpstartActivity jumpstartActivity, boolean z, boolean z2, Continuation<? super JumpstartActivity$onSaveSessionError$1$2> continuation) {
        super(2, continuation);
        this.this$0 = jumpstartActivity;
        this.$overrideLock = z;
        this.$estimateReady = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JumpstartActivity$onSaveSessionError$1$2(this.this$0, this.$overrideLock, this.$estimateReady, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JumpstartActivity$onSaveSessionError$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r11.this$0, r11.$estimateReady, false, null, false, r11, 14, null) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            goto L63
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            goto L38
        L1e:
            r0 = move-exception
            r12 = r0
            goto L4e
        L21:
            kotlin.ResultKt.throwOnFailure(r12)
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity r12 = r11.this$0     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel r12 = r12.getViewModel()     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            boolean r1 = r11.$overrideLock     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            r4 = r11
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            r11.label = r3     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            java.lang.Object r12 = r12.saveWorkfile(r1, r4)     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            if (r12 != r0) goto L38
            goto L4d
        L38:
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity r3 = r11.this$0     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            boolean r4 = r11.$estimateReady     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            r11.label = r2     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 14
            r10 = 0
            java.lang.Object r11 = com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError -> L1e
            if (r11 != r0) goto L63
        L4d:
            return r0
        L4e:
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity r0 = r11.this$0
            com.cccis.framework.core.common.exceptions.CCCException r1 = new com.cccis.framework.core.common.exceptions.CCCException
            java.lang.String r2 = "Failed to save workfile from retry prompt"
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            r1.<init>(r2, r12)
            java.lang.Exception r1 = (java.lang.Exception) r1
            boolean r2 = r11.$estimateReady
            r4 = 4
            r5 = 0
            r3 = 0
            com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.onSaveSessionError$default(r0, r1, r2, r3, r4, r5)
        L63:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onSaveSessionError$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
