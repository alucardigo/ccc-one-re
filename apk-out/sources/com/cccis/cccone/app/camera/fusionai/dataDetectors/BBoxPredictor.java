package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.os.EnvironmentCompat;
import com.cccis.cccone.app.ml.TFLiteGpuThread;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: BBoxPredictor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0007\u0018\u0000 72\u00020\u0001:\u000267B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020\r2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020(J\u0018\u0010*\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u0013H\u0002J.\u0010,\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002J!\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0002\u00101J!\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0002\u00101J7\u00103\u001a\b\u0012\u0004\u0012\u00020%0$2\u0012\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0002\u00105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;", "", "model", "Lorg/tensorflow/lite/Interpreter;", "<init>", "(Lorg/tensorflow/lite/Interpreter;)V", "grids", "", "", "[[F", "strides", "lock", "paddedBitmap", "Landroid/graphics/Bitmap;", "paddedCanvas", "Landroid/graphics/Canvas;", "paddedPaint", "Landroid/graphics/Paint;", "paddedPixels", "", "inputBuffer", "Ljava/nio/ByteBuffer;", "inputFloats", "Ljava/nio/FloatBuffer;", "rawOutShape", "rawOut", "[[[F", "transposedShape", "transposedOut", "x1Buf", "y1Buf", "x2Buf", "y2Buf", "scoresBuf", "classIdsBuf", "makePredictions", "", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor$Prediction;", "bitmap", "confThreshold", "", "nmsThreshold", "preprocessForDet", "inputShape", "runInference", "input", "outShape", "rawOutputFor", "shape", "([I)[[[F", "transposedOutputFor", "decodeYolox", "raw", "([[[FFF)Ljava/util/List;", "Prediction", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BBoxPredictor {
    public static final int INPUT_SIZE = 640;
    public static final int NUM_ANCHORS = 8400;
    public static final int NUM_CLASSES = 55;
    private int[] classIdsBuf;
    private final float[][] grids;
    private ByteBuffer inputBuffer;
    private FloatBuffer inputFloats;
    private final Object lock;
    private final Interpreter model;
    private Bitmap paddedBitmap;
    private Canvas paddedCanvas;
    private final Paint paddedPaint;
    private int[] paddedPixels;
    private float[][][] rawOut;
    private int[] rawOutShape;
    private float[] scoresBuf;
    private final float[] strides;
    private float[][][] transposedOut;
    private int[] transposedShape;
    private float[] x1Buf;
    private float[] x2Buf;
    private float[] y1Buf;
    private float[] y2Buf;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> CLASS_LABELS = CollectionsKt.listOf((Object[]) new String[]{"AK", "AL", "AR", "AZ", "CA", "CO", "CT", "DC", "DE", "FL", "GA", "HI", "IA", "ID", "IL", "IN", "KS", "KY", "LA", "MA", "MD", "ME", "MI", "MN", "MO", "MS", "MT", "NC", "ND", "NE", "NH", "NJ", "NM", "NV", "NY", "OH", "OK", "OR", "PA", "RI", "SC", "SD", "TN", "TX", "UN", "UT", "VA", "VT", "WA", "WI", "WV", "WY", "NOT_LP", "ODO", "NOT_ODO"});
    private static final Set<Integer> lpClassIndices = CollectionsKt.toSet(new IntRange(0, 51));
    private static final Set<Integer> odoClassIndices = SetsKt.setOf(53);

    public BBoxPredictor(Interpreter model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.lock = new Object();
        this.paddedPaint = new Paint(2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int[] iArr = {8, 16, 32};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            int i3 = 640 / i2;
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < i3; i5++) {
                    arrayList.add(new float[]{i5, i4});
                    arrayList2.add(Float.valueOf(i2));
                }
            }
        }
        float[][] fArr = (float[][]) arrayList.toArray(new float[0][]);
        this.grids = fArr;
        this.strides = CollectionsKt.toFloatArray(arrayList2);
        ITracer.traceDebug$default(TracerKt.getTracerX(), "BBoxPredictor: initialized with " + fArr.length + " anchors", null, 2, null);
    }

    /* JADX INFO: compiled from: BBoxPredictor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor$Prediction;", "", "classIndex", "", "className", "", "confidence", "", "bbox", "Landroid/graphics/RectF;", "<init>", "(ILjava/lang/String;FLandroid/graphics/RectF;)V", "getClassIndex", "()I", "getClassName", "()Ljava/lang/String;", "getConfidence", "()F", "getBbox", "()Landroid/graphics/RectF;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Prediction {
        public static final int $stable = 8;
        private final RectF bbox;
        private final int classIndex;
        private final String className;
        private final float confidence;

        public static /* synthetic */ Prediction copy$default(Prediction prediction, int i, String str, float f, RectF rectF, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = prediction.classIndex;
            }
            if ((i2 & 2) != 0) {
                str = prediction.className;
            }
            if ((i2 & 4) != 0) {
                f = prediction.confidence;
            }
            if ((i2 & 8) != 0) {
                rectF = prediction.bbox;
            }
            return prediction.copy(i, str, f, rectF);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getClassIndex() {
            return this.classIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getClassName() {
            return this.className;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getConfidence() {
            return this.confidence;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RectF getBbox() {
            return this.bbox;
        }

        public final Prediction copy(int classIndex, String className, float confidence, RectF bbox) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(bbox, "bbox");
            return new Prediction(classIndex, className, confidence, bbox);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Prediction)) {
                return false;
            }
            Prediction prediction = (Prediction) other;
            return this.classIndex == prediction.classIndex && Intrinsics.areEqual(this.className, prediction.className) && Float.compare(this.confidence, prediction.confidence) == 0 && Intrinsics.areEqual(this.bbox, prediction.bbox);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.classIndex) * 31) + this.className.hashCode()) * 31) + Float.hashCode(this.confidence)) * 31) + this.bbox.hashCode();
        }

        public String toString() {
            return "Prediction(classIndex=" + this.classIndex + ", className=" + this.className + ", confidence=" + this.confidence + ", bbox=" + this.bbox + ")";
        }

        public Prediction(int i, String className, float f, RectF bbox) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(bbox, "bbox");
            this.classIndex = i;
            this.className = className;
            this.confidence = f;
            this.bbox = bbox;
        }

        public final int getClassIndex() {
            return this.classIndex;
        }

        public final String getClassName() {
            return this.className;
        }

        public final float getConfidence() {
            return this.confidence;
        }

        public final RectF getBbox() {
            return this.bbox;
        }
    }

    public static /* synthetic */ List makePredictions$default(BBoxPredictor bBoxPredictor, Bitmap bitmap, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        if ((i & 4) != 0) {
            f2 = 0.45f;
        }
        return bBoxPredictor.makePredictions(bitmap, f, f2);
    }

    public final List<Prediction> makePredictions(Bitmap bitmap, float confThreshold, float nmsThreshold) {
        List<Prediction> listRunInference;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        synchronized (this.lock) {
            int[] iArrShape = this.model.getInputTensor(0).shape();
            Intrinsics.checkNotNull(iArrShape);
            ByteBuffer byteBufferPreprocessForDet = preprocessForDet(bitmap, iArrShape);
            int[] iArrShape2 = this.model.getOutputTensor(0).shape();
            Intrinsics.checkNotNull(iArrShape2);
            listRunInference = runInference(byteBufferPreprocessForDet, iArrShape2, confThreshold, nmsThreshold);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "BBoxPredictor: " + listRunInference.size() + " detections after NMS", null, 2, null);
        }
        return listRunInference;
    }

    private final ByteBuffer preprocessForDet(Bitmap bitmap, int[] inputShape) {
        int width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f = width;
        float fMin = Math.min(640.0f / height, 640.0f / f);
        float fMax = Math.max(1.0f, f * fMin);
        float fMax2 = Math.max(1.0f, height * fMin);
        float f2 = (640.0f - fMax) / 2.0f;
        float f3 = (640.0f - fMax2) / 2.0f;
        Bitmap bitmapCreateBitmap = this.paddedBitmap;
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(640, 640, Bitmap.Config.ARGB_8888);
            this.paddedBitmap = bitmapCreateBitmap;
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "also(...)");
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        Canvas canvas = this.paddedCanvas;
        if (canvas == null) {
            canvas = new Canvas(bitmap2);
            this.paddedCanvas = canvas;
        }
        bitmap2.eraseColor(Color.rgb(114, 114, 114));
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(f2, f3, fMax + f2, fMax2 + f3), this.paddedPaint);
        int[] iArr = this.paddedPixels;
        if (iArr == null) {
            iArr = new int[409600];
            this.paddedPixels = iArr;
        }
        int[] iArr2 = iArr;
        bitmap2.getPixels(iArr2, 0, 640, 0, 0, 640, 640);
        ByteBuffer byteBufferOrder = this.inputBuffer;
        if (byteBufferOrder == null) {
            byteBufferOrder = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
            this.inputBuffer = byteBufferOrder;
            this.inputFloats = byteBufferOrder.asFloatBuffer();
        }
        FloatBuffer floatBuffer = this.inputFloats;
        Intrinsics.checkNotNull(floatBuffer);
        byteBufferOrder.clear();
        int i = 0;
        if (inputShape.length < 4 || inputShape[1] != 3) {
            int i2 = 0;
            while (i < 409600) {
                int i3 = iArr2[i];
                floatBuffer.put(i2, i3 & 255);
                floatBuffer.put(i2 + 1, (i3 >> 8) & 255);
                floatBuffer.put(i2 + 2, (i3 >> 16) & 255);
                i2 += 3;
                i++;
            }
        } else {
            while (i < 409600) {
                int i4 = iArr2[i];
                floatBuffer.put(i, i4 & 255);
                floatBuffer.put(409600 + i, (i4 >> 8) & 255);
                floatBuffer.put(819200 + i, (i4 >> 16) & 255);
                i++;
            }
        }
        byteBufferOrder.rewind();
        Intrinsics.checkNotNull(byteBufferOrder);
        return byteBufferOrder;
    }

    private final List<Prediction> runInference(final ByteBuffer input, int[] outShape, float confThreshold, float nmsThreshold) {
        int i = outShape.length > 0 ? outShape[0] : 1;
        int i2 = 1 < outShape.length ? outShape[1] : NUM_ANCHORS;
        int i3 = 2 < outShape.length ? outShape[2] : 60;
        boolean z = i2 <= 128 && i3 >= 1000;
        final float[][][] fArrRawOutputFor = rawOutputFor(new int[]{i, i2, i3});
        if (z) {
            TFLiteGpuThread.INSTANCE.runOn(this.model, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.BBoxPredictor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BBoxPredictor.runInference$lambda$3(this.f$0, input, fArrRawOutputFor);
                }
            });
            float[][][] fArrTransposedOutputFor = transposedOutputFor(new int[]{i, i3, i2});
            for (int i4 = 0; i4 < i; i4++) {
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i3; i6++) {
                        fArrTransposedOutputFor[i4][i6][i5] = fArrRawOutputFor[i4][i5][i6];
                    }
                }
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "BBoxPredictor: transposed output from [" + i + "," + i2 + "," + i3 + "] to [" + i + "," + i3 + "," + i2 + "]", null, 2, null);
            fArrRawOutputFor = fArrTransposedOutputFor;
        }
        if (!z) {
            TFLiteGpuThread.INSTANCE.runOn(this.model, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.BBoxPredictor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BBoxPredictor.runInference$lambda$4(this.f$0, input, fArrRawOutputFor);
                }
            });
        }
        return decodeYolox(fArrRawOutputFor, confThreshold, nmsThreshold);
    }

    static final Unit runInference$lambda$3(BBoxPredictor bBoxPredictor, ByteBuffer byteBuffer, float[][][] fArr) {
        bBoxPredictor.model.run(byteBuffer, fArr);
        return Unit.INSTANCE;
    }

    static final Unit runInference$lambda$4(BBoxPredictor bBoxPredictor, ByteBuffer byteBuffer, float[][][] fArr) {
        bBoxPredictor.model.run(byteBuffer, fArr);
        return Unit.INSTANCE;
    }

    private final float[][][] rawOutputFor(int[] shape) {
        int[] iArr;
        float[][][] fArr = this.rawOut;
        if (fArr != null && (iArr = this.rawOutShape) != null && Arrays.equals(iArr, shape)) {
            return fArr;
        }
        int i = shape[0];
        float[][][] fArr2 = new float[i][][];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = shape[1];
            float[][] fArr3 = new float[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr3[i4] = new float[shape[2]];
            }
            fArr2[i2] = fArr3;
        }
        this.rawOut = fArr2;
        this.rawOutShape = shape;
        return fArr2;
    }

    private final float[][][] transposedOutputFor(int[] shape) {
        int[] iArr;
        float[][][] fArr = this.transposedOut;
        if (fArr != null && (iArr = this.transposedShape) != null && Arrays.equals(iArr, shape)) {
            return fArr;
        }
        int i = shape[0];
        float[][][] fArr2 = new float[i][][];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = shape[1];
            float[][] fArr3 = new float[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr3[i4] = new float[shape[2]];
            }
            fArr2[i2] = fArr3;
        }
        this.transposedOut = fArr2;
        this.transposedShape = shape;
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    /* JADX WARN: Code duplicated, block: B:53:0x0081  */
    private final List<Prediction> decodeYolox(float[][][] raw, float confThreshold, float nmsThreshold) {
        ArrayList arrayList;
        int i = 0;
        float[][] fArr = raw[0];
        int iMin = Math.min(fArr.length, Math.min(this.grids.length, this.strides.length));
        if (iMin == 0) {
            return CollectionsKt.emptyList();
        }
        int iMax = Math.max(iMin, this.grids.length);
        float[] fArr2 = this.x1Buf;
        if (fArr2 == null) {
            fArr2 = new float[iMax];
            this.x1Buf = fArr2;
        } else {
            if (fArr2.length < iMin) {
                fArr2 = null;
            }
            if (fArr2 == null) {
                fArr2 = new float[iMax];
                this.x1Buf = fArr2;
            }
        }
        float[] fArr3 = this.y1Buf;
        if (fArr3 == null) {
            fArr3 = new float[iMax];
            this.y1Buf = fArr3;
        } else {
            if (fArr3.length < iMin) {
                fArr3 = null;
            }
            if (fArr3 == null) {
                fArr3 = new float[iMax];
                this.y1Buf = fArr3;
            }
        }
        float[] fArr4 = this.x2Buf;
        if (fArr4 == null) {
            fArr4 = new float[iMax];
            this.x2Buf = fArr4;
        } else {
            if (fArr4.length < iMin) {
                fArr4 = null;
            }
            if (fArr4 == null) {
                fArr4 = new float[iMax];
                this.x2Buf = fArr4;
            }
        }
        float[] fArr5 = this.y2Buf;
        if (fArr5 == null) {
            fArr5 = new float[iMax];
            this.y2Buf = fArr5;
        } else {
            if (fArr5.length < iMin) {
                fArr5 = null;
            }
            if (fArr5 == null) {
                fArr5 = new float[iMax];
                this.y2Buf = fArr5;
            }
        }
        final float[] fArr6 = this.scoresBuf;
        if (fArr6 == null) {
            fArr6 = new float[iMax];
            this.scoresBuf = fArr6;
        } else {
            if (fArr6.length < iMin) {
                fArr6 = null;
            }
            if (fArr6 == null) {
                fArr6 = new float[iMax];
                this.scoresBuf = fArr6;
            }
        }
        int[] iArr = this.classIdsBuf;
        if (iArr == null) {
            iArr = new int[iMax];
            this.classIdsBuf = iArr;
        } else {
            if (iArr.length < iMin) {
                iArr = null;
            }
            if (iArr == null) {
                iArr = new int[iMax];
                this.classIdsBuf = iArr;
            }
        }
        int i2 = 0;
        while (i2 < iMin) {
            float f = this.strides[i2];
            float[] fArr7 = fArr[i2];
            float f2 = fArr7[0];
            float[] fArr8 = this.grids[i2];
            float f3 = (f2 + fArr8[0]) * f;
            float f4 = (fArr7[1] + fArr8[1]) * f;
            float fExp = ((float) Math.exp(fArr7[2])) * f;
            float[] fArr9 = fArr3;
            float fExp2 = ((float) Math.exp(fArr[i2][3])) * f;
            float f5 = fExp / 2.0f;
            fArr2[i2] = f3 - f5;
            float f6 = fExp2 / 2.0f;
            fArr9[i2] = f4 - f6;
            fArr4[i2] = f3 + f5;
            fArr5[i2] = f4 + f6;
            float[] fArr10 = fArr[i2];
            float f7 = fArr10[4];
            if (f7 < 0.1f) {
                fArr6[i2] = 0.0f;
                iArr[i2] = 0;
            } else {
                int iMin2 = Math.min(55, Math.max(0, fArr10.length - 5));
                int i3 = 0;
                float f8 = 0.0f;
                for (int i4 = 0; i4 < iMin2; i4++) {
                    float f9 = fArr[i2][i4 + 5];
                    if (f9 > f8) {
                        i3 = i4;
                        f8 = f9;
                    }
                }
                fArr6[i2] = f7 * f8;
                iArr[i2] = i3;
            }
            i2++;
            fArr3 = fArr9;
        }
        float[] fArr11 = fArr3;
        float f10 = 0.0f;
        IntRange intRangeUntil = RangesKt.until(0, iMin);
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : intRangeUntil) {
            if (fArr6[num.intValue()] >= confThreshold) {
                arrayList2.add(num);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            float f11 = fArr6[0];
            if (!Float.isNaN(f11)) {
                for (int i5 = 1; i5 < iMin; i5++) {
                    float f12 = fArr6[i5];
                    if (Float.isNaN(f12)) {
                        f11 = f12;
                        break;
                    }
                    if (f11 < f12) {
                        f11 = f12;
                    }
                }
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "BBoxPredictor: 0 candidates above threshold=" + confThreshold + ", maxScore=" + f11, null, 2, null);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList4 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList3) {
            Integer numValueOf = Integer.valueOf(iArr[((Number) obj).intValue()]);
            Object obj2 = linkedHashMap.get(numValueOf);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            List listSortedWith = CollectionsKt.sortedWith((List) it.next(), new Comparator() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.BBoxPredictor$decodeYolox$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Float.valueOf(fArr6[((Number) t2).intValue()]), Float.valueOf(fArr6[((Number) t).intValue()]));
                }
            });
            boolean[] zArr = new boolean[listSortedWith.size()];
            int size = listSortedWith.size();
            int i6 = i;
            while (i6 < size) {
                if (!zArr[i6]) {
                    int iIntValue = ((Number) listSortedWith.get(i6)).intValue();
                    arrayList4.add(Integer.valueOf(iIntValue));
                    int i7 = i6 + 1;
                    int size2 = listSortedWith.size();
                    while (i7 < size2) {
                        if (zArr[i7]) {
                            arrayList = arrayList4;
                        } else {
                            int iIntValue2 = ((Number) listSortedWith.get(i7)).intValue();
                            arrayList = arrayList4;
                            float fMax = Math.max(0.0f, Math.min(fArr5[iIntValue], fArr5[iIntValue2]) - Math.max(fArr11[iIntValue], fArr11[iIntValue2])) * Math.max(f10, Math.min(fArr4[iIntValue], fArr4[iIntValue2]) - Math.max(fArr2[iIntValue], fArr2[iIntValue2]));
                            float f13 = (((fArr4[iIntValue] - fArr2[iIntValue]) * (fArr5[iIntValue] - fArr11[iIntValue])) + ((fArr4[iIntValue2] - fArr2[iIntValue2]) * (fArr5[iIntValue2] - fArr11[iIntValue2]))) - fMax;
                            f10 = 0.0f;
                            if ((f13 > 0.0f ? fMax / f13 : 0.0f) > nmsThreshold) {
                                zArr[i7] = true;
                            }
                        }
                        i7++;
                        arrayList4 = arrayList;
                    }
                }
                i6++;
                i = 0;
                arrayList4 = arrayList4;
            }
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.cccis.cccone.app.camera.fusionai.dataDetectors.BBoxPredictor$decodeYolox$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(fArr6[((Number) t2).intValue()]), Float.valueOf(fArr6[((Number) t).intValue()]));
            }
        });
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
        Iterator it2 = listSortedWith2.iterator();
        while (it2.hasNext()) {
            int iIntValue3 = ((Number) it2.next()).intValue();
            int i8 = iArr[iIntValue3];
            List<String> list = CLASS_LABELS;
            arrayList5.add(new Prediction(i8, (i8 < 0 || i8 >= list.size()) ? EnvironmentCompat.MEDIA_UNKNOWN : list.get(i8), fArr6[iIntValue3], new RectF(fArr2[iIntValue3], fArr11[iIntValue3], fArr4[iIntValue3], fArr5[iIntValue3])));
        }
        return arrayList5;
    }

    /* JADX INFO: compiled from: BBoxPredictor.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor$Companion;", "", "<init>", "()V", "INPUT_SIZE", "", "NUM_ANCHORS", "NUM_CLASSES", "CLASS_LABELS", "", "", "getCLASS_LABELS", "()Ljava/util/List;", "lpClassIndices", "", "getLpClassIndices", "()Ljava/util/Set;", "odoClassIndices", "getOdoClassIndices", "reverseLetterbox", "Lkotlin/Pair;", "Landroid/graphics/RectF;", "", "bbox", "bitmap", "Landroid/graphics/Bitmap;", "denormalizedRect", "normalized", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getCLASS_LABELS() {
            return BBoxPredictor.CLASS_LABELS;
        }

        public final Set<Integer> getLpClassIndices() {
            return BBoxPredictor.lpClassIndices;
        }

        public final Set<Integer> getOdoClassIndices() {
            return BBoxPredictor.odoClassIndices;
        }

        public final Pair<RectF, Float> reverseLetterbox(RectF bbox, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bbox, "bbox");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            int width = bitmap.getWidth();
            float height = bitmap.getHeight();
            float f = width;
            float fMin = Math.min(640.0f / height, 640.0f / f);
            float fMax = (640.0f - Math.max(1.0f, f * fMin)) / 2.0f;
            float fMax2 = (640.0f - Math.max(1.0f, height * fMin)) / 2.0f;
            float f2 = (bbox.left - fMax) / fMin;
            float f3 = (bbox.top - fMax2) / fMin;
            float f4 = (bbox.right - fMax) / fMin;
            float f5 = (bbox.bottom - fMax2) / fMin;
            float fCoerceIn = RangesKt.coerceIn(f2 / f, 0.0f, 1.0f);
            float fCoerceIn2 = RangesKt.coerceIn(f3 / height, 0.0f, 1.0f);
            return new Pair<>(new RectF(fCoerceIn, fCoerceIn2, RangesKt.coerceIn(f4 / f, fCoerceIn, 1.0f), RangesKt.coerceIn(f5 / height, fCoerceIn2, 1.0f)), Float.valueOf(f / height));
        }

        public final RectF denormalizedRect(RectF normalized, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(normalized, "normalized");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            return new RectF(normalized.left * width, normalized.top * height, normalized.right * width, normalized.bottom * height);
        }
    }
}
