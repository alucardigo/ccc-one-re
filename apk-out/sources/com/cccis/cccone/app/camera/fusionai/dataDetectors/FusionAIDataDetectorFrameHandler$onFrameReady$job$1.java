package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import com.cccis.cccone.app.camera.fusionai.FusionAICameraPreviewFrame;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FusionAIDataDetectorFrameHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler$onFrameReady$job$1", f = "FusionAIDataDetectorFrameHandler.kt", i = {0}, l = {62}, m = "invokeSuspend", n = {"processedBytes"}, nl = {71}, s = {"L$0"}, v = 2)
final class FusionAIDataDetectorFrameHandler$onFrameReady$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionAICameraPreviewFrame $frame;
    Object L$0;
    int label;
    final /* synthetic */ FusionAIDataDetectorFrameHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIDataDetectorFrameHandler$onFrameReady$job$1(FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, FusionAICameraPreviewFrame fusionAICameraPreviewFrame, Continuation<? super FusionAIDataDetectorFrameHandler$onFrameReady$job$1> continuation) {
        super(2, continuation);
        this.this$0 = fusionAIDataDetectorFrameHandler;
        this.$frame = fusionAICameraPreviewFrame;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAIDataDetectorFrameHandler$onFrameReady$job$1(this.this$0, this.$frame, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIDataDetectorFrameHandler$onFrameReady$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] bArrResizeAndCompressToDetectorByteLimit = this.this$0.resizeAndCompressToDetectorByteLimit(this.$frame);
            if (bArrResizeAndCompressToDetectorByteLimit != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(bArrResizeAndCompressToDetectorByteLimit);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass1(this.this$0, bArrResizeAndCompressToDetectorByteLimit, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler$onFrameReady$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIDataDetectorFrameHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler$onFrameReady$job$1$1", f = "FusionAIDataDetectorFrameHandler.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, nl = {65}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $processedBytes;
        int label;
        final /* synthetic */ FusionAIDataDetectorFrameHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, byte[] bArr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fusionAIDataDetectorFrameHandler;
            this.$processedBytes = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$processedBytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.this$0.onFrameCaptured;
                    byte[] bArr = this.$processedBytes;
                    this.label = 1;
                    if (function2.invoke(bArr, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceInfo("Failed to run data detection on image.  " + e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }
}
