package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.navigation.NavHostController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$4$2", f = "JumpstartActivity.kt", i = {0, 1, 1, 2, 2}, l = {452, 453, 464}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$LaunchedEffect", "estimateReady", "$this$LaunchedEffect", "ex"}, nl = {453, 454, 465}, s = {"L$0", "L$0", "Z$0", "L$0", "L$1"}, v = 2)
final class JumpstartActivity$onCreate$2$1$2$1$1$4$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<CoroutineScope> $buildEstimateScope;
    final /* synthetic */ CoroutineScope $cancelScope;
    final /* synthetic */ NavHostController $navController;
    private /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ JumpstartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JumpstartActivity$onCreate$2$1$2$1$1$4$2(Ref.ObjectRef<CoroutineScope> objectRef, JumpstartActivity jumpstartActivity, CoroutineScope coroutineScope, NavHostController navHostController, Continuation<? super JumpstartActivity$onCreate$2$1$2$1$1$4$2> continuation) {
        super(2, continuation);
        this.$buildEstimateScope = objectRef;
        this.this$0 = jumpstartActivity;
        this.$cancelScope = coroutineScope;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JumpstartActivity$onCreate$2$1$2$1$1$4$2 jumpstartActivity$onCreate$2$1$2$1$1$4$2 = new JumpstartActivity$onCreate$2$1$2$1$1$4$2(this.$buildEstimateScope, this.this$0, this.$cancelScope, this.$navController, continuation);
        jumpstartActivity$onCreate$2$1$2$1$1$4$2.L$0 = obj;
        return jumpstartActivity$onCreate$2$1$2$1$1$4$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JumpstartActivity$onCreate$2$1$2$1$1$4$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r14.this$0, r7, false, null, false, r14, 14, null) == r2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d0, code lost:
    
        if (r14.this$0.onWorkfileLocked(((com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError) r0).getInnerEx(), r14) == r2) goto L35;
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$4$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$4$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$4$2$1", f = "JumpstartActivity.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, nl = {459}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ JumpstartActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(JumpstartActivity jumpstartActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = jumpstartActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (JumpstartActivity.dismissJumpstart$default(this.this$0, false, false, null, false, this, 14, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
