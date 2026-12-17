package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.content.DialogInterface;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2", f = "JumpstartActivity.kt", i = {0, 1, 1, 2, 2}, l = {236, 246, 249}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$LaunchedEffect", "estLineError", "$this$LaunchedEffect", "validationError"}, nl = {237, 247, 250}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
final class JumpstartActivity$onCreate$2$1$2$1$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $cancelScope;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ Ref.ObjectRef<CoroutineScope> $partsScope;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ JumpstartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JumpstartActivity$onCreate$2$1$2$1$1$1$2(Ref.ObjectRef<CoroutineScope> objectRef, JumpstartActivity jumpstartActivity, NavHostController navHostController, CoroutineScope coroutineScope, Continuation<? super JumpstartActivity$onCreate$2$1$2$1$1$1$2> continuation) {
        super(2, continuation);
        this.$partsScope = objectRef;
        this.this$0 = jumpstartActivity;
        this.$navController = navHostController;
        this.$cancelScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JumpstartActivity$onCreate$2$1$2$1$1$1$2 jumpstartActivity$onCreate$2$1$2$1$1$1$2 = new JumpstartActivity$onCreate$2$1$2$1$1$1$2(this.$partsScope, this.this$0, this.$navController, this.$cancelScope, continuation);
        jumpstartActivity$onCreate$2$1$2$1$1$1$2.L$0 = obj;
        return jumpstartActivity$onCreate$2$1$2$1$1$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JumpstartActivity$onCreate$2$1$2$1$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x015f, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r17.this$0, false, false, r0, false, r17, 11, null) == r3) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0186, code lost:
    
        if (com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity.dismissJumpstart$default(r17.this$0, true, false, null, true, r17, 6, null) == r3) goto L46;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2$1", f = "JumpstartActivity.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, nl = {243}, s = {}, v = 2)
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
                if (JumpstartActivity.dismissJumpstart$default(this.this$0, false, false, null, false, this, 15, null) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: JumpstartActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity$onCreate$2$1$2$1$1$1$2$2", f = "JumpstartActivity.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, nl = {256}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ JumpstartActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JumpstartActivity jumpstartActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = jumpstartActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (JumpstartActivity.dismissJumpstart$default(this.this$0, false, false, null, false, this, 15, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$0(CoroutineScope coroutineScope, JumpstartActivity jumpstartActivity, DialogInterface dialogInterface) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new JumpstartActivity$onCreate$2$1$2$1$1$1$2$3$1$1(jumpstartActivity, null), 3, null);
    }
}
