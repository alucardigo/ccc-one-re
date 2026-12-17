package com.cccis.cccone.app.camera.fusionai.models;

import com.cccis.cccone.app.ml.TFLiteInterpreterHandle;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: TFLiteModelHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.models.TFLiteModelHolder$unload$1$1", f = "TFLiteModelHolder.kt", i = {0, 0}, l = {126}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {127}, s = {"L$0", "I$0"}, v = 2)
final class TFLiteModelHolder$unload$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TFLiteModelHolder $this_runCatching;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TFLiteModelHolder$unload$1$1(TFLiteModelHolder tFLiteModelHolder, Continuation<? super TFLiteModelHolder$unload$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = tFLiteModelHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TFLiteModelHolder$unload$1$1(this.$this_runCatching, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TFLiteModelHolder$unload$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        TFLiteModelHolder tFLiteModelHolder;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.$this_runCatching.unloadMutex;
            TFLiteModelHolder tFLiteModelHolder2 = this.$this_runCatching;
            this.L$0 = mutex2;
            this.L$1 = tFLiteModelHolder2;
            this.I$0 = 0;
            this.label = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            tFLiteModelHolder = tFLiteModelHolder2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tFLiteModelHolder = (TFLiteModelHolder) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            TFLiteInterpreterHandle tFLiteInterpreterHandle = tFLiteModelHolder.handle;
            ByteBuffer byteBuffer = tFLiteModelHolder.modelBuffer;
            tFLiteModelHolder.handle = null;
            tFLiteModelHolder.modelBuffer = null;
            tFLiteModelHolder.releaseLocked(tFLiteInterpreterHandle, byteBuffer);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
