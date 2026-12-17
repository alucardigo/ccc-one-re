package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DataDetectorResult;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.IFusionAIDataDetectionEngine;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.OverlayText;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.fuel.FuelData;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FuelMLModelDetectionEngine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/FuelMLModelDetectionEngine;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/IFusionAIDataDetectionEngine;", "modelRunner", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/IFuelMLModelRunner;", "<init>", "(Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/IFuelMLModelRunner;)V", "detect", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "context", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FuelMLModelDetectionEngine implements IFusionAIDataDetectionEngine {
    public static final int $stable = 8;
    private final IFuelMLModelRunner modelRunner;

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.dataDetectors.FuelMLModelDetectionEngine$detect$1, reason: invalid class name */
    /* JADX INFO: compiled from: FuelMLModelDetectionEngine.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.FuelMLModelDetectionEngine", f = "FuelMLModelDetectionEngine.kt", i = {0, 0}, l = {55}, m = "detect", n = {"context", "bitmap"}, nl = {56}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FuelMLModelDetectionEngine.this.detect(null, this);
        }
    }

    public FuelMLModelDetectionEngine(IFuelMLModelRunner modelRunner) {
        Intrinsics.checkNotNullParameter(modelRunner, "modelRunner");
        this.modelRunner = modelRunner;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007f A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0037, B:27:0x007a, B:29:0x007f, B:32:0x00d1), top: B:45:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d1 A[Catch: all -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0037, B:27:0x007a, B:29:0x007f, B:32:0x00d1), top: B:45:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x007f, please report this as an issue */
    @Override // com.cccis.cccone.rfmobilex.fusionai.dataDetector.IFusionAIDataDetectionEngine
    public Object detect(DetectionContext detectionContext, Continuation<? super DataDetectorResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Bitmap bitmap;
        Integer num;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = (Bitmap) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                num = (Integer) obj;
                if (num != null) {
                    FuelMLModelDetectionEngine fuelMLModelDetectionEngine = this;
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "FuelMLModel: No fuel gauge detected (no-op)", null, 2, null);
                    FusionAICameraViewKt.safeRecycle(bitmap);
                    return null;
                }
                int iIntValue = num.intValue();
                ITracer.traceDebug$default(TracerKt.getTracerX(), "FuelMLModel: Detected fuel level: " + iIntValue + "%", null, 2, null);
                DataDetectorResult dataDetectorResult = new DataDetectorResult(DetectorKind.FUEL, 0.7f, null, new OverlayText(iIntValue + "%", null, CollectionsKt.emptyList()), new FuelData(Boxing.boxInt(iIntValue), "fuel"), CollectionsKt.emptyList());
                FusionAICameraViewKt.safeRecycle(bitmap);
                return dataDetectorResult;
            } catch (Throwable th) {
                th = th;
                FusionAICameraViewKt.safeRecycle(bitmap);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(detectionContext.getImageBytes(), 0, detectionContext.getImageBytes().length);
            if (bitmapDecodeByteArray == null) {
                FuelMLModelDetectionEngine fuelMLModelDetectionEngine2 = this;
                TracerKt.getTracerX().traceWarning("FuelMLModel: Failed to decode image bytes");
                return null;
            }
            try {
                IFuelMLModelRunner iFuelMLModelRunner = this.modelRunner;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(detectionContext);
                anonymousClass1.L$1 = bitmapDecodeByteArray;
                anonymousClass1.label = 1;
                Object objInferFuelPercent = iFuelMLModelRunner.inferFuelPercent(bitmapDecodeByteArray, anonymousClass1);
                if (objInferFuelPercent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bitmap = bitmapDecodeByteArray;
                obj = objInferFuelPercent;
                num = (Integer) obj;
                if (num != null) {
                    FuelMLModelDetectionEngine fuelMLModelDetectionEngine3 = this;
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "FuelMLModel: No fuel gauge detected (no-op)", null, 2, null);
                    FusionAICameraViewKt.safeRecycle(bitmap);
                    return null;
                }
                int iIntValue2 = num.intValue();
                ITracer.traceDebug$default(TracerKt.getTracerX(), "FuelMLModel: Detected fuel level: " + iIntValue2 + "%", null, 2, null);
                DataDetectorResult dataDetectorResult2 = new DataDetectorResult(DetectorKind.FUEL, 0.7f, null, new OverlayText(iIntValue2 + "%", null, CollectionsKt.emptyList()), new FuelData(Boxing.boxInt(iIntValue2), "fuel"), CollectionsKt.emptyList());
                FusionAICameraViewKt.safeRecycle(bitmap);
                return dataDetectorResult2;
            } catch (Throwable th2) {
                th = th2;
                bitmap = bitmapDecodeByteArray;
                FusionAICameraViewKt.safeRecycle(bitmap);
                throw th;
            }
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("FuelMLModel: Detection failed", e);
            return null;
        }
    }
}
