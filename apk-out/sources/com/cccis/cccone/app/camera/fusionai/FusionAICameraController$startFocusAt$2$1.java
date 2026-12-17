package com.cccis.cccone.app.camera.fusionai;

import androidx.camera.core.Camera;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.core.content.ContextCompat;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController$startFocusAt$2$1", f = "FusionAICameraView.kt", i = {0, 0}, l = {1736}, m = "invokeSuspend", n = {"$this$withContext", "$i$f$suspendCancellableCoroutine"}, nl = {1736}, s = {"L$0", "I$0"}, v = 2)
final class FusionAICameraController$startFocusAt$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ FocusMeteringAction $action;
    final /* synthetic */ Camera $activeCamera;
    final /* synthetic */ FusionAICameraController $this_runCatching;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraController$startFocusAt$2$1(Camera camera, FocusMeteringAction focusMeteringAction, FusionAICameraController fusionAICameraController, Continuation<? super FusionAICameraController$startFocusAt$2$1> continuation) {
        super(2, continuation);
        this.$activeCamera = camera;
        this.$action = focusMeteringAction;
        this.$this_runCatching = fusionAICameraController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FusionAICameraController$startFocusAt$2$1 fusionAICameraController$startFocusAt$2$1 = new FusionAICameraController$startFocusAt$2$1(this.$activeCamera, this.$action, this.$this_runCatching, continuation);
        fusionAICameraController$startFocusAt$2$1.L$0 = obj;
        return fusionAICameraController$startFocusAt$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((FusionAICameraController$startFocusAt$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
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
        Camera camera = this.$activeCamera;
        FocusMeteringAction focusMeteringAction = this.$action;
        FusionAICameraController fusionAICameraController = this.$this_runCatching;
        this.L$0 = coroutineScope;
        this.L$1 = camera;
        this.L$2 = focusMeteringAction;
        this.L$3 = fusionAICameraController;
        this.I$0 = 0;
        this.label = 1;
        FusionAICameraController$startFocusAt$2$1 fusionAICameraController$startFocusAt$2$1 = this;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(fusionAICameraController$startFocusAt$2$1), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final ListenableFuture<FocusMeteringResult> listenableFutureStartFocusAndMetering = camera.getCameraControl().startFocusAndMetering(focusMeteringAction);
        Intrinsics.checkNotNullExpressionValue(listenableFutureStartFocusAndMetering, "startFocusAndMetering(...)");
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$startFocusAt$2$1$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                listenableFutureStartFocusAndMetering.cancel(true);
            }
        });
        listenableFutureStartFocusAndMetering.addListener(new Runnable() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$startFocusAt$2$1$1$2
            @Override // java.lang.Runnable
            public final void run() {
                Object objM12054constructorimpl;
                if (cancellableContinuationImpl2.isActive()) {
                    ListenableFuture<FocusMeteringResult> listenableFuture = listenableFutureStartFocusAndMetering;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM12054constructorimpl = Result.m12054constructorimpl(Boolean.valueOf(listenableFuture.get().isFocusSuccessful()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                        objM12054constructorimpl = false;
                    }
                    Boolean bool = (Boolean) objM12054constructorimpl;
                    bool.booleanValue();
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m12054constructorimpl(bool));
                }
            }
        }, ContextCompat.getMainExecutor(fusionAICameraController.context));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(fusionAICameraController$startFocusAt$2$1);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }
}
