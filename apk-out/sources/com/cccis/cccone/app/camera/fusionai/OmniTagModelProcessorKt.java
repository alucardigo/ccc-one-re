package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: OmniTagModelProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u001c\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"MODEL_INPUT_SIZE", "", "MODEL_INPUT_SHAPE", "", "taskByClassCount", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "buildOutputPlan", "Lcom/cccis/cccone/app/camera/fusionai/OutputPlan;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "fillModelInputBuffer", "", "Landroid/graphics/Bitmap;", "buffer", "Ljava/nio/ByteBuffer;", "rgbValues", "argMaxIndex", "", "([F)Ljava/lang/Integer;", "FLOAT32_BYTES", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OmniTagModelProcessorKt {
    private static final int FLOAT32_BYTES = 4;
    private static final int MODEL_INPUT_SIZE = 256;
    private static final int[] MODEL_INPUT_SHAPE = {1, 256, 256, 3};
    private static final Map<Integer, PredictionTask> taskByClassCount = MapsKt.mapOf(TuplesKt.to(13, PredictionTask.Location), TuplesKt.to(8, PredictionTask.VehicleInfo), TuplesKt.to(4, PredictionTask.ZoomLevel), TuplesKt.to(12, PredictionTask.InteriorPanel), TuplesKt.to(11, PredictionTask.OtherExteriorPanel), TuplesKt.to(2, PredictionTask.Relevancy), TuplesKt.to(38, PredictionTask.VisiblePanels), TuplesKt.to(1, PredictionTask.DamageScore));

    /* JADX INFO: Access modifiers changed from: private */
    public static final OutputPlan buildOutputPlan(Interpreter interpreter) {
        PredictionTask predictionTask;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i = 0; i < outputTensorCount; i++) {
            int[] iArrShape = interpreter.getOutputTensor(i).shape();
            if (iArrShape.length == 2 && (predictionTask = taskByClassCount.get(Integer.valueOf(iArrShape[1]))) != null) {
                float[] fArr = new float[iArrShape[1]];
                map.put(Integer.valueOf(i), new float[][]{fArr});
                map2.put(predictionTask, fArr);
            }
        }
        return new OutputPlan(map, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillModelInputBuffer(Bitmap bitmap, ByteBuffer byteBuffer, int[] iArr) {
        int width = bitmap.getWidth() * bitmap.getHeight();
        if (iArr.length < width) {
            throw new IllegalArgumentException(("pixel scratch too small: " + iArr.length + " < " + width).toString());
        }
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        byteBuffer.rewind();
        for (int i = 0; i < width; i++) {
            int i2 = iArr[i];
            byteBuffer.putFloat((i2 >> 16) & 255);
            byteBuffer.putFloat((i2 >> 8) & 255);
            byteBuffer.putFloat(i2 & 255);
        }
        byteBuffer.rewind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer argMaxIndex(float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        int i = 0;
        float f = fArr[0];
        int length = fArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            float f2 = fArr[i2];
            if (f2 > f) {
                i = i2;
                f = f2;
            }
        }
        return Integer.valueOf(i);
    }
}
