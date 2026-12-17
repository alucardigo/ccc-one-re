package com.cccis.framework.camera.core.camera2;

import com.cccis.framework.camera.core.TakePhotoResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Camera2Controller.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.framework.camera.core.camera2.Camera2Controller$takePhoto$2$1", f = "Camera2Controller.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, nl = {70}, s = {}, v = 2)
final class Camera2Controller$takePhoto$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Continuation<TakePhotoResult> $it;
    int label;
    final /* synthetic */ Camera2Controller this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    Camera2Controller$takePhoto$2$1(Camera2Controller camera2Controller, Continuation<? super TakePhotoResult> continuation, Continuation<? super Camera2Controller$takePhoto$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = camera2Controller;
        this.$it = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Camera2Controller$takePhoto$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Camera2Controller$takePhoto$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.this$0.getCamera().takePhoto(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Continuation<TakePhotoResult> continuation = this.$it;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl((TakePhotoResult) obj));
        } catch (Exception e) {
            Continuation<TakePhotoResult> continuation2 = this.$it;
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(e)));
        }
        return Unit.INSTANCE;
    }
}
