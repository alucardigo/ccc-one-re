package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt;
import com.cccis.cccone.app.camera.fusionai.models.AndroidFuelGaugeClassifierModel;
import com.cccis.cccone.app.camera.fusionai.models.AndroidFuelGaugeDetectorAIModel;
import com.cccis.cccone.app.ml.TFLiteGpuThread;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: AndroidFuelMLModelRunner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001fJ\u0017\u0010 \u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010!J$\u0010\"\u001a\u0004\u0018\u00010#2\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#0&0%H\u0002J\u0018\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020#H\u0002J\u0010\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001b¨\u0006-"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/AndroidFuelMLModelRunner;", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/IFuelMLModelRunner;", "detectorModel", "Lcom/cccis/cccone/app/camera/fusionai/models/AndroidFuelGaugeDetectorAIModel;", "classifierModel", "Lcom/cccis/cccone/app/camera/fusionai/models/AndroidFuelGaugeClassifierModel;", "<init>", "(Lcom/cccis/cccone/app/camera/fusionai/models/AndroidFuelGaugeDetectorAIModel;Lcom/cccis/cccone/app/camera/fusionai/models/AndroidFuelGaugeClassifierModel;)V", "lock", "", "letterboxBitmap", "Landroid/graphics/Bitmap;", "letterboxCanvas", "Landroid/graphics/Canvas;", "letterboxPaint", "Landroid/graphics/Paint;", "letterboxPixels", "", "detectorBuffer", "Ljava/nio/ByteBuffer;", "detectorOutput", "", "", "[[[F", "classifierPixels", "classifierBuffer", "classifierOutput", "[[F", "inferFuelPercent", "", "bitmap", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inferFuelPercentLocked", "(Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "nms", "Landroid/graphics/RectF;", "candidates", "", "Lkotlin/Pair;", "", "iou", "a", "b", "softmax", "logits", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidFuelMLModelRunner implements IFuelMLModelRunner {
    public static final int $stable = 8;
    private ByteBuffer classifierBuffer;
    private final AndroidFuelGaugeClassifierModel classifierModel;
    private float[][] classifierOutput;
    private int[] classifierPixels;
    private ByteBuffer detectorBuffer;
    private final AndroidFuelGaugeDetectorAIModel detectorModel;
    private float[][][] detectorOutput;
    private Bitmap letterboxBitmap;
    private Canvas letterboxCanvas;
    private final Paint letterboxPaint;
    private int[] letterboxPixels;
    private final Object lock;

    public AndroidFuelMLModelRunner(AndroidFuelGaugeDetectorAIModel detectorModel, AndroidFuelGaugeClassifierModel classifierModel) {
        Intrinsics.checkNotNullParameter(detectorModel, "detectorModel");
        Intrinsics.checkNotNullParameter(classifierModel, "classifierModel");
        this.detectorModel = detectorModel;
        this.classifierModel = classifierModel;
        this.lock = new Object();
        this.letterboxPaint = new Paint(2);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFuelMLModelRunner$inferFuelPercent$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFuelMLModelRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFuelMLModelRunner$inferFuelPercent$2", f = "AndroidFuelMLModelRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Bitmap bitmap, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidFuelMLModelRunner.this.new AnonymousClass2(this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numInferFuelPercentLocked;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = AndroidFuelMLModelRunner.this.lock;
                AndroidFuelMLModelRunner androidFuelMLModelRunner = AndroidFuelMLModelRunner.this;
                Bitmap bitmap = this.$bitmap;
                synchronized (obj2) {
                    numInferFuelPercentLocked = androidFuelMLModelRunner.inferFuelPercentLocked(bitmap);
                }
                return numInferFuelPercentLocked;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.IFuelMLModelRunner
    public Object inferFuelPercent(Bitmap bitmap, Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(bitmap, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer inferFuelPercentLocked(Bitmap bitmap) {
        Integer next;
        try {
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            float fMin = Math.min(640.0f / width, 640.0f / height);
            Bitmap bitmapCreateBitmap = this.letterboxBitmap;
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(640, 640, Bitmap.Config.ARGB_8888);
                this.letterboxBitmap = bitmapCreateBitmap;
            }
            Canvas canvas = this.letterboxCanvas;
            if (canvas == null) {
                canvas = new Canvas(bitmapCreateBitmap);
                this.letterboxCanvas = canvas;
            }
            bitmapCreateBitmap.eraseColor(Color.rgb(114, 114, 114));
            float f = 0.0f;
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, width * fMin, height * fMin), this.letterboxPaint);
            ByteBuffer byteBufferOrder = this.detectorBuffer;
            if (byteBufferOrder == null) {
                byteBufferOrder = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
                this.detectorBuffer = byteBufferOrder;
            }
            final ByteBuffer byteBuffer = byteBufferOrder;
            int[] iArr = this.letterboxPixels;
            if (iArr == null) {
                iArr = new int[409600];
                this.letterboxPixels = iArr;
            }
            bitmapCreateBitmap.getPixels(iArr, 0, 640, 0, 0, 640, 640);
            byteBuffer.clear();
            int i = 0;
            for (int i2 : iArr) {
                byteBuffer.putFloat(Color.red(i2));
                byteBuffer.putFloat(Color.green(i2));
                byteBuffer.putFloat(Color.blue(i2));
            }
            byteBuffer.rewind();
            final Interpreter interpreter = this.detectorModel.getInterpreter();
            if (interpreter == null) {
                AndroidFuelMLModelRunner androidFuelMLModelRunner = this;
                TracerKt.getTracerX().traceWarning("AndroidFuelMLModelRunner: detector interpreter not loaded");
                return null;
            }
            final float[][][] fArr = this.detectorOutput;
            if (fArr == null) {
                float[][] fArr2 = new float[BBoxPredictor.NUM_ANCHORS][];
                for (int i3 = 0; i3 < 8400; i3++) {
                    fArr2[i3] = new float[6];
                }
                float[][][] fArr3 = {fArr2};
                this.detectorOutput = fArr3;
                fArr = fArr3;
            }
            TFLiteGpuThread.INSTANCE.runOn(interpreter, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFuelMLModelRunner$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AndroidFuelMLModelRunner.inferFuelPercentLocked$lambda$6(interpreter, byteBuffer, fArr);
                }
            });
            ArrayList arrayList = new ArrayList();
            float[][] fArr4 = fArr[0];
            int length = fArr4.length;
            int i4 = 0;
            while (i4 < length) {
                float[] fArr5 = fArr4[i4];
                float f2 = fArr5[4];
                if (f2 > 0.25f) {
                    float f3 = fArr5[i];
                    float f4 = fArr5[1];
                    float f5 = fArr5[2] / 2.0f;
                    float f6 = fArr5[3] / 2.0f;
                    arrayList.add(TuplesKt.to(Float.valueOf(f2), new RectF(f3 - f5, f4 - f6, f3 + f5, f4 + f6)));
                }
                i4++;
                i = i;
                f = f;
            }
            int i5 = i;
            float f7 = f;
            if (arrayList.isEmpty()) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "AndroidFuelMLModelRunner: no detections above threshold", null, 2, null);
                return null;
            }
            RectF rectFNms = nms(arrayList);
            if (rectFNms == null) {
                AndroidFuelMLModelRunner androidFuelMLModelRunner2 = this;
                ITracer.traceDebug$default(TracerKt.getTracerX(), "AndroidFuelMLModelRunner: NMS returned no candidates", null, 2, null);
                return null;
            }
            float fCoerceIn = RangesKt.coerceIn((rectFNms.left - f7) / fMin, f7, width);
            float fCoerceIn2 = RangesKt.coerceIn((rectFNms.top - f7) / fMin, f7, height);
            float fCoerceIn3 = RangesKt.coerceIn((rectFNms.right - f7) / fMin, f7, width);
            float fCoerceIn4 = RangesKt.coerceIn((rectFNms.bottom - f7) / fMin, f7, height);
            float f8 = (fCoerceIn3 - fCoerceIn) * 0.1f;
            float fCoerceIn5 = RangesKt.coerceIn(fCoerceIn - f8, f7, width);
            float f9 = (fCoerceIn4 - fCoerceIn2) * 0.1f;
            float fCoerceIn6 = RangesKt.coerceIn(fCoerceIn2 - f9, f7, height);
            float fCoerceIn7 = RangesKt.coerceIn(fCoerceIn3 + f8, f7, width);
            float fCoerceIn8 = RangesKt.coerceIn(fCoerceIn4 + f9, f7, height);
            if (fCoerceIn7 > fCoerceIn5 && fCoerceIn8 > fCoerceIn6) {
                int i6 = (int) fCoerceIn5;
                int i7 = (int) fCoerceIn6;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, i6, i7, RangesKt.coerceAtLeast(((int) fCoerceIn7) - i6, 1), RangesKt.coerceAtLeast(((int) fCoerceIn8) - i7, 1));
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                int[] iArr2 = this.classifierPixels;
                if (iArr2 == null) {
                    iArr2 = new int[50176];
                    this.classifierPixels = iArr2;
                }
                int[] iArr3 = iArr2;
                try {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap2, 224, 224, true);
                    try {
                        bitmapCreateScaledBitmap.getPixels(iArr3, 0, 224, 0, 0, 224, 224);
                        FusionAICameraViewKt.safeRecycle(bitmapCreateScaledBitmap);
                        FusionAICameraViewKt.safeRecycle(bitmapCreateBitmap2);
                        final ByteBuffer byteBufferOrder2 = this.classifierBuffer;
                        if (byteBufferOrder2 == null) {
                            byteBufferOrder2 = ByteBuffer.allocateDirect(602112).order(ByteOrder.nativeOrder());
                            this.classifierBuffer = byteBufferOrder2;
                        }
                        byteBufferOrder2.clear();
                        int length2 = iArr3.length;
                        for (int i8 = i5; i8 < length2; i8++) {
                            int i9 = iArr3[i8];
                            byteBufferOrder2.putFloat(((Color.red(i9) / 255.0f) - AndroidFuelMLModelRunnerKt.CLASSIFIER_MEAN[i5]) / AndroidFuelMLModelRunnerKt.CLASSIFIER_STD[i5]);
                            byteBufferOrder2.putFloat(((Color.green(i9) / 255.0f) - AndroidFuelMLModelRunnerKt.CLASSIFIER_MEAN[1]) / AndroidFuelMLModelRunnerKt.CLASSIFIER_STD[1]);
                            byteBufferOrder2.putFloat(((Color.blue(i9) / 255.0f) - AndroidFuelMLModelRunnerKt.CLASSIFIER_MEAN[2]) / AndroidFuelMLModelRunnerKt.CLASSIFIER_STD[2]);
                        }
                        byteBufferOrder2.rewind();
                        final Interpreter interpreter2 = this.classifierModel.getInterpreter();
                        if (interpreter2 == null) {
                            AndroidFuelMLModelRunner androidFuelMLModelRunner3 = this;
                            TracerKt.getTracerX().traceWarning("AndroidFuelMLModelRunner: classifier interpreter not loaded");
                            return null;
                        }
                        final float[][] fArr6 = this.classifierOutput;
                        if (fArr6 == null) {
                            float[][] fArr7 = {new float[5]};
                            this.classifierOutput = fArr7;
                            fArr6 = fArr7;
                        }
                        TFLiteGpuThread.INSTANCE.runOn(interpreter2, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFuelMLModelRunner$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AndroidFuelMLModelRunner.inferFuelPercentLocked$lambda$12(interpreter2, byteBufferOrder2, fArr6);
                            }
                        });
                        float[] fArrSoftmax = softmax(fArr6[i5]);
                        Iterator<Integer> it = ArraysKt.getIndices(fArrSoftmax).iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                float f10 = fArrSoftmax[next.intValue()];
                                do {
                                    Integer next2 = it.next();
                                    float f11 = fArrSoftmax[next2.intValue()];
                                    if (Float.compare(f10, f11) < 0) {
                                        next = next2;
                                        f10 = f11;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Integer num = next;
                        int i10 = AndroidFuelMLModelRunnerKt.FUEL_PERCENT_MAP[num != null ? num.intValue() : i5];
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "AndroidFuelMLModelRunner: detection success, fuel=" + i10 + "%", null, 2, null);
                        return Integer.valueOf(i10);
                    } catch (Throwable th) {
                        FusionAICameraViewKt.safeRecycle(bitmapCreateScaledBitmap);
                        throw th;
                    }
                } catch (Throwable th2) {
                    FusionAICameraViewKt.safeRecycle(bitmapCreateBitmap2);
                    throw th2;
                }
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "AndroidFuelMLModelRunner: expanded box has zero area", null, 2, null);
            return null;
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("AndroidFuelMLModelRunner: inference failed", e);
            return null;
        }
    }

    static final Unit inferFuelPercentLocked$lambda$6(Interpreter interpreter, ByteBuffer byteBuffer, float[][][] fArr) {
        interpreter.run(byteBuffer, fArr);
        return Unit.INSTANCE;
    }

    static final Unit inferFuelPercentLocked$lambda$12(Interpreter interpreter, ByteBuffer byteBuffer, float[][] fArr) {
        interpreter.run(byteBuffer, fArr);
        return Unit.INSTANCE;
    }

    private final RectF nms(List<? extends Pair<Float, ? extends RectF>> candidates) {
        List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(candidates, new Comparator() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFuelMLModelRunner$nms$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Float) ((Pair) t2).getFirst(), (Float) ((Pair) t).getFirst());
            }
        }));
        ArrayList arrayList = new ArrayList();
        while (!mutableList.isEmpty()) {
            final RectF rectF = (RectF) ((Pair) mutableList.remove(0)).component2();
            arrayList.add(rectF);
            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFuelMLModelRunner$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AndroidFuelMLModelRunner.nms$lambda$1(this.f$0, rectF, (Pair) obj));
                }
            });
        }
        return (RectF) CollectionsKt.firstOrNull((List) arrayList);
    }

    static final boolean nms$lambda$1(AndroidFuelMLModelRunner androidFuelMLModelRunner, RectF rectF, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return androidFuelMLModelRunner.iou(rectF, (RectF) pair.component2()) > 0.45f;
    }

    private final float iou(RectF a, RectF b) {
        float fMax = Math.max(a.left, b.left);
        float fMax2 = Math.max(a.top, b.top);
        float fMin = Math.min(a.right, b.right);
        float fMin2 = Math.min(a.bottom, b.bottom);
        if (fMin <= fMax || fMin2 <= fMax2) {
            return 0.0f;
        }
        float f = (fMin - fMax) * (fMin2 - fMax2);
        return f / ((((a.right - a.left) * (a.bottom - a.top)) + ((b.right - b.left) * (b.bottom - b.top))) - f);
    }

    private final float[] softmax(float[] logits) {
        Float fMaxOrNull = ArraysKt.maxOrNull(logits);
        float fFloatValue = fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f;
        int length = logits.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = (float) Math.exp(logits[i] - fFloatValue);
        }
        float fSum = ArraysKt.sum(fArr);
        float[] fArr2 = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            fArr2[i2] = fArr[i2] / fSum;
        }
        return fArr2;
    }
}
