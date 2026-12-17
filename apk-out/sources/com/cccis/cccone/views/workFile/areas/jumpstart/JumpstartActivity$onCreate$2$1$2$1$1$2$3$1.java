package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.compose.runtime.MutableState;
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
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$2$3$1", f = "JumpstartActivity.kt", i = {0, 1, 1, 2, 2}, l = {322, 332, 333}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "estLineError", "$this$launch", "estLineError"}, nl = {323, 333, 334}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
final class JumpstartActivity$onCreate$2$1$2$1$1$2$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $cancelScope;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ Ref.ObjectRef<CoroutineScope> $questionsScope;
    final /* synthetic */ MutableState<Boolean> $shouldShowCloud$delegate;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ JumpstartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JumpstartActivity$onCreate$2$1$2$1$1$2$3$1(Ref.ObjectRef<CoroutineScope> objectRef, JumpstartActivity jumpstartActivity, NavHostController navHostController, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Continuation<? super JumpstartActivity$onCreate$2$1$2$1$1$2$3$1> continuation) {
        super(2, continuation);
        this.$questionsScope = objectRef;
        this.this$0 = jumpstartActivity;
        this.$navController = navHostController;
        this.$cancelScope = coroutineScope;
        this.$shouldShowCloud$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JumpstartActivity$onCreate$2$1$2$1$1$2$3$1 jumpstartActivity$onCreate$2$1$2$1$1$2$3$1 = new JumpstartActivity$onCreate$2$1$2$1$1$2$3$1(this.$questionsScope, this.this$0, this.$navController, this.$cancelScope, this.$shouldShowCloud$delegate, continuation);
        jumpstartActivity$onCreate$2$1$2$1$1$2$3$1.L$0 = obj;
        return jumpstartActivity$onCreate$2$1$2$1$1$2$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JumpstartActivity$onCreate$2$1$2$1$1$2$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fe, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r12.this$0, true, false, null, false, r12, 14, null) == r2) goto L38;
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$2$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$2$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$2$3$1$1", f = "JumpstartActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $shouldShowCloud$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableState<Boolean> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$shouldShowCloud$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$shouldShowCloud$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                JumpstartActivity.onCreate$lambda$1$0$2(this.$shouldShowCloud$delegate, false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
