package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.CharacterConfidence;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DataDetectorResult;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectedBoundingBox;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.IFusionAIDataDetectionEngine;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.OverlayText;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OCRDetectionEngineBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH$J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u001a\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u000eX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010¨\u0006-"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/OCRDetectionEngineBase;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/IFusionAIDataDetectionEngine;", "bboxPredictor", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;", "paddlePredictor", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;", "<init>", "(Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;)V", "bboxClassIndices", "", "", "getBboxClassIndices", "()Ljava/util/Set;", "allowedCharset", "", "getAllowedCharset", "()Ljava/lang/String;", "detectorKind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "getDetectorKind", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "debugTag", "getDebugTag", "makeData", "", "ocrText", "prediction", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor$Prediction;", "detect", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "context", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectFromBitmap", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unreadResult", "normalizedBox", "Landroid/graphics/RectF;", "imageAspectRatio", "", "cropBitmap", "source", "rect", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OCRDetectionEngineBase implements IFusionAIDataDetectionEngine {
    public static final int $stable = 8;
    private final BBoxPredictor bboxPredictor;
    private final PaddleTextPredictor paddlePredictor;

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase$detect$1, reason: invalid class name */
    /* JADX INFO: compiled from: OCRDetectionEngineBase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase", f = "OCRDetectionEngineBase.kt", i = {0, 0, 0}, l = {69}, m = "detect$suspendImpl", n = {"$this", "context", "bitmap"}, nl = {71}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OCRDetectionEngineBase.detect$suspendImpl(OCRDetectionEngineBase.this, null, this);
        }
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.dataDetector.IFusionAIDataDetectionEngine
    public Object detect(DetectionContext detectionContext, Continuation<? super DataDetectorResult> continuation) {
        return detect$suspendImpl(this, detectionContext, continuation);
    }

    protected abstract String getAllowedCharset();

    protected abstract Set<Integer> getBboxClassIndices();

    protected abstract String getDebugTag();

    protected abstract DetectorKind getDetectorKind();

    protected abstract Object makeData(String ocrText, BBoxPredictor.Prediction prediction);

    public OCRDetectionEngineBase(BBoxPredictor bboxPredictor, PaddleTextPredictor paddlePredictor) {
        Intrinsics.checkNotNullParameter(bboxPredictor, "bboxPredictor");
        Intrinsics.checkNotNullParameter(paddlePredictor, "paddlePredictor");
        this.bboxPredictor = bboxPredictor;
        this.paddlePredictor = paddlePredictor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object detect$suspendImpl(OCRDetectionEngineBase oCRDetectionEngineBase, DetectionContext detectionContext, Continuation<? super DataDetectorResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Exception e;
        Bitmap bitmap;
        Throwable th;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = oCRDetectionEngineBase.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = oCRDetectionEngineBase.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    try {
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(detectionContext.getImageBytes(), 0, detectionContext.getImageBytes().length);
                        if (bitmapDecodeByteArray == null) {
                            TracerKt.getTracerX().traceWarning(oCRDetectionEngineBase.getDebugTag() + ": Failed to decode image bytes");
                            return null;
                        }
                        try {
                            anonymousClass1.L$0 = oCRDetectionEngineBase;
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(detectionContext);
                            anonymousClass1.L$2 = bitmapDecodeByteArray;
                            anonymousClass1.label = 1;
                            Object objDetectFromBitmap = oCRDetectionEngineBase.detectFromBitmap(bitmapDecodeByteArray, anonymousClass1);
                            if (objDetectFromBitmap == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bitmap = bitmapDecodeByteArray;
                            obj = objDetectFromBitmap;
                        } catch (Throwable th2) {
                            bitmap = bitmapDecodeByteArray;
                            th = th2;
                            FusionAICameraViewKt.safeRecycle(bitmap);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        TracerKt.getTracerX().traceError(oCRDetectionEngineBase.getDebugTag() + ": Detection failed", e);
                        return null;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap = (Bitmap) anonymousClass1.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    FusionAICameraViewKt.safeRecycle(bitmap);
                    throw th;
                }
            }
            DataDetectorResult dataDetectorResult = (DataDetectorResult) obj;
            FusionAICameraViewKt.safeRecycle(bitmap);
            return dataDetectorResult;
        } catch (Exception e4) {
            e = e4;
            oCRDetectionEngineBase = detectionContext;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object detectFromBitmap(Bitmap bitmap, Continuation<? super DataDetectorResult> continuation) {
        Object next;
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            TracerKt.getTracerX().traceWarning(getDebugTag() + ": Bitmap has zero width or height, skipping bbox prediction");
            return null;
        }
        List listMakePredictions$default = BBoxPredictor.makePredictions$default(this.bboxPredictor, bitmap, 0.0f, 0.0f, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMakePredictions$default) {
            if (getBboxClassIndices().contains(Boxing.boxInt(((BBoxPredictor.Prediction) obj).getClassIndex()))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float confidence = ((BBoxPredictor.Prediction) next).getConfidence();
                do {
                    Object next2 = it.next();
                    float confidence2 = ((BBoxPredictor.Prediction) next2).getConfidence();
                    if (Float.compare(confidence, confidence2) < 0) {
                        next = next2;
                        confidence = confidence2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        BBoxPredictor.Prediction prediction = (BBoxPredictor.Prediction) next;
        if (prediction == null) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), getDebugTag() + ": No valid predictions found", null, 2, null);
            return null;
        }
        float width = bitmap.getWidth() / bitmap.getHeight();
        ITracer.traceDebug$default(TracerKt.getTracerX(), getDebugTag() + ": Best prediction: class=" + prediction.getClassName() + ", conf=" + prediction.getConfidence(), null, 2, null);
        RectF first = BBoxPredictor.INSTANCE.reverseLetterbox(prediction.getBbox(), bitmap).getFirst();
        Bitmap bitmapCropBitmap = cropBitmap(bitmap, BBoxPredictor.INSTANCE.denormalizedRect(first, bitmap));
        if (bitmapCropBitmap == null) {
            TracerKt.getTracerX().traceWarning(getDebugTag() + ": Failed to crop bitmap");
            return unreadResult(first, width);
        }
        try {
            PaddleTextPredictor.Result resultPredict$default = PaddleTextPredictor.predict$default(this.paddlePredictor, bitmapCropBitmap, getAllowedCharset(), 0.0f, getDebugTag(), 4, null);
            if (resultPredict$default.getText().length() != 0 && !Intrinsics.areEqual(resultPredict$default.getText(), "--")) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), getDebugTag() + ": OCR result: text='" + resultPredict$default.getText() + "', conf=" + resultPredict$default.getConfidence(), null, 2, null);
                List<PaddleTextPredictor.CharProb> charProbs = resultPredict$default.getCharProbs();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(charProbs, 10));
                for (PaddleTextPredictor.CharProb charProb : charProbs) {
                    arrayList2.add(new CharacterConfidence(charProb.getCharacter(), charProb.getProbability()));
                }
                ArrayList arrayList3 = arrayList2;
                return new DataDetectorResult(getDetectorKind(), resultPredict$default.getConfidence(), new DetectedBoundingBox(first.left, first.top, first.width(), first.height(), width), new OverlayText(resultPredict$default.getText(), null, arrayList3), makeData(resultPredict$default.getText(), prediction), arrayList3);
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), getDebugTag() + ": OCR returned empty or '--' text", null, 2, null);
            return unreadResult(first, width);
        } finally {
            FusionAICameraViewKt.safeRecycle(bitmapCropBitmap);
        }
    }

    private final DataDetectorResult unreadResult(RectF normalizedBox, float imageAspectRatio) {
        return new DataDetectorResult(getDetectorKind(), 0.0f, new DetectedBoundingBox(normalizedBox.left, normalizedBox.top, normalizedBox.width(), normalizedBox.height(), imageAspectRatio), null, null, null, 56, null);
    }

    private final Bitmap cropBitmap(Bitmap source, RectF rect) {
        try {
            int iCoerceIn = RangesKt.coerceIn((int) rect.left, 0, source.getWidth() - 1);
            int iCoerceIn2 = RangesKt.coerceIn((int) rect.top, 0, source.getHeight() - 1);
            int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((int) rect.width(), 1), source.getWidth() - iCoerceIn);
            int iCoerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((int) rect.height(), 1), source.getHeight() - iCoerceIn2);
            if (iCoerceAtMost > 0 && iCoerceAtMost2 > 0) {
                return Bitmap.createBitmap(source, iCoerceIn, iCoerceIn2, iCoerceAtMost, iCoerceAtMost2);
            }
            TracerKt.getTracerX().traceWarning(getDebugTag() + ": Invalid crop dimensions: w=" + iCoerceAtMost + ", h=" + iCoerceAtMost2);
            return null;
        } catch (Exception e) {
            TracerKt.getTracerX().traceError(getDebugTag() + ": Crop failed", e);
            return null;
        }
    }
}
