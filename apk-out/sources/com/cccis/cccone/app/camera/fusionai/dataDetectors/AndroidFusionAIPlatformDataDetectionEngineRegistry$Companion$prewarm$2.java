package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidFusionAIPlatformDataDetectionEngineRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2", f = "AndroidFusionAIPlatformDataDetectionEngineRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BBoxPredictor $bbox;
    final /* synthetic */ PaddleTextPredictor $paddle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2(BBoxPredictor bBoxPredictor, PaddleTextPredictor paddleTextPredictor, Continuation<? super AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2> continuation) {
        super(2, continuation);
        this.$bbox = bBoxPredictor;
        this.$paddle = paddleTextPredictor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2(this.$bbox, this.$paddle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(640, 640, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawColor(-16777216);
        try {
            try {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Registry prewarm starting", null, 2, null);
                BBoxPredictor.makePredictions$default(this.$bbox, bitmapCreateBitmap, 0.0f, 0.0f, 6, null);
                PaddleTextPredictor.predict$default(this.$paddle, bitmapCreateBitmap, null, 0.0f, "Prewarm", 6, null);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Registry prewarm completed", null, 2, null);
            } catch (Exception e) {
                TracerKt.getTracerX().traceWarning("Registry prewarm failed (non-fatal): " + e.getMessage());
            }
            return Unit.INSTANCE;
        } finally {
            bitmapCreateBitmap.recycle();
        }
    }
}
