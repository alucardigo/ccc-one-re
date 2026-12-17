package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.AIModelResultInfo;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FusionAICameraFrameHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0017\u001a\u00020\fJ\b\u0010\u001c\u001a\u00020\u0005H\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraFrameHandler;", "Lcom/cccis/cccone/app/camera/fusionai/IFusionAICameraFrameHandler;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "isActive", "", "frameClassifier", "Lcom/cccis/cccone/app/camera/fusionai/IOmniTagModelProcessor;", "onAIModelInfoCaptured", "Lkotlin/Function2;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/AIModelResultInfo;", "", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;ZLcom/cccis/cccone/app/camera/fusionai/IOmniTagModelProcessor;Lkotlin/jvm/functions/Function2;)V", "()Z", "setActive", "(Z)V", "isProcessing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastInferenceTimestampMs", "", "throttleMs", "setMLModelIfNeeded", "requestedFrameEdge", "", "getRequestedFrameEdge", "()Ljava/lang/Integer;", "canAcceptFrame", "onFrameReady", TypedValues.AttributesType.S_FRAME, "Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraPreviewFrame;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraFrameHandler implements IFusionAICameraFrameHandler {
    public static final int $stable = 8;
    private final CoroutineScope coroutineScope;
    private final IOmniTagModelProcessor frameClassifier;
    private boolean isActive;
    private final AtomicBoolean isProcessing;
    private long lastInferenceTimestampMs;
    private final Function2<AIModelResultInfo, byte[], Unit> onAIModelInfoCaptured;
    private final long throttleMs;

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAICameraFrameHandler(CoroutineScope coroutineScope, boolean z, IOmniTagModelProcessor frameClassifier, Function2<? super AIModelResultInfo, ? super byte[], Unit> onAIModelInfoCaptured) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(frameClassifier, "frameClassifier");
        Intrinsics.checkNotNullParameter(onAIModelInfoCaptured, "onAIModelInfoCaptured");
        this.coroutineScope = coroutineScope;
        this.isActive = z;
        this.frameClassifier = frameClassifier;
        this.onAIModelInfoCaptured = onAIModelInfoCaptured;
        this.isProcessing = new AtomicBoolean(false);
        this.throttleMs = 66L;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public /* bridge */ Integer getMaxFrameEdge() {
        return super.getMaxFrameEdge();
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    /* JADX INFO: renamed from: isActive, reason: from getter */
    public boolean getIsActive() {
        return this.isActive;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public void setActive(boolean z) {
        this.isActive = z;
    }

    public /* synthetic */ FusionAICameraFrameHandler(CoroutineScope coroutineScope, boolean z, OmniTagModelProcessor omniTagModelProcessor, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? true : z, (i & 4) != 0 ? new OmniTagModelProcessor() : omniTagModelProcessor, function2);
    }

    public final void setMLModelIfNeeded() {
        this.frameClassifier.warmUp();
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public Integer getRequestedFrameEdge() {
        return 256;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public boolean canAcceptFrame() {
        return getIsActive() && System.currentTimeMillis() - this.lastInferenceTimestampMs >= this.throttleMs && !this.isProcessing.get();
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler
    public void onFrameReady(FusionAICameraPreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        setMLModelIfNeeded();
        if (!getIsActive()) {
            frame.release();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastInferenceTimestampMs < this.throttleMs) {
            frame.release();
        } else if (!this.isProcessing.compareAndSet(false, true)) {
            frame.release();
        } else {
            this.lastInferenceTimestampMs = jCurrentTimeMillis;
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, Dispatchers.getDefault(), null, new AnonymousClass1(frame, this, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraFrameHandler$onFrameReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraFrameHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraFrameHandler$onFrameReady$1", f = "FusionAICameraFrameHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FusionAICameraPreviewFrame $frame;
        int label;
        final /* synthetic */ FusionAICameraFrameHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FusionAICameraPreviewFrame fusionAICameraPreviewFrame, FusionAICameraFrameHandler fusionAICameraFrameHandler, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$frame = fusionAICameraPreviewFrame;
            this.this$0 = fusionAICameraFrameHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$frame, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapCreateScaledBitmap = null;
            try {
                if (this.$frame.getBitmap().getWidth() == 256 && this.$frame.getBitmap().getHeight() == 256) {
                    bitmapCreateScaledBitmap = this.$frame.getBitmap();
                } else {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.$frame.getBitmap(), 256, 256, true);
                }
                byte[] jpegBytes = this.$frame.getJpegBytes();
                if (jpegBytes == null) {
                    jpegBytes = FusionAICameraViewKt.toJpegByteArray(bitmapCreateScaledBitmap, 78);
                }
                OmniTagPredictionResult omniTagPredictionResultClassify = this.this$0.frameClassifier.classify(bitmapCreateScaledBitmap);
                if (!omniTagPredictionResultClassify.getHeads().isEmpty() && jpegBytes != null) {
                    this.this$0.onAIModelInfoCaptured.invoke(new AIModelResultInfo(omniTagPredictionResultClassify), jpegBytes);
                }
                if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != this.$frame.getBitmap()) {
                }
            } catch (Throwable th) {
                try {
                    TracerKt.getTracerX().traceInfo("Failed to classify image.  " + th.getMessage());
                } finally {
                    if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != this.$frame.getBitmap()) {
                        FusionAICameraViewKt.safeRecycle(bitmapCreateScaledBitmap);
                    }
                    this.$frame.release();
                    this.this$0.isProcessing.set(false);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
