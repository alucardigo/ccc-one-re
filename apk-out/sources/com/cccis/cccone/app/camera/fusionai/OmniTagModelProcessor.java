package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel;
import com.cccis.cccone.app.ml.TFLiteGpuThread;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagClassProbability;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagThresholds;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: compiled from: OmniTagModelProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J!\u0010\u0019\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001b0\u0011H\u0000¢\u0006\u0002\b\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00132\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/OmniTagModelProcessor;", "Lcom/cccis/cccone/app/camera/fusionai/IOmniTagModelProcessor;", "<init>", "()V", "visiblePanelsThreshold", "", "inputByteBuffer", "Ljava/nio/ByteBuffer;", "inputFeature", "Lorg/tensorflow/lite/support/tensorbuffer/TensorBuffer;", "pixelScratch", "", "outputPlanCache", "Lkotlin/Pair;", "Lorg/tensorflow/lite/Interpreter;", "Lcom/cccis/cccone/app/camera/fusionai/OutputPlan;", "taskClassLists", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "", "", "classify", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "bitmap", "Landroid/graphics/Bitmap;", "parsePredictions", "taskOutputs", "", "parsePredictions$androidApp", "selectMultiLabelIndices", "", "probabilities", "warmUp", "", "outputPlanFor", "interpreter", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OmniTagModelProcessor implements IOmniTagModelProcessor {
    public static final int $stable = 8;
    private final ByteBuffer inputByteBuffer;
    private final TensorBuffer inputFeature;
    private volatile Pair<Interpreter, OutputPlan> outputPlanCache;
    private int[] pixelScratch;
    private final Map<PredictionTask, List<String>> taskClassLists;
    private final float visiblePanelsThreshold = 0.35f;

    /* JADX INFO: compiled from: OmniTagModelProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PredictionTask.values().length];
            try {
                iArr[PredictionTask.Location.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PredictionTask.VehicleInfo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OmniTagModelProcessor() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(786432).order(ByteOrder.nativeOrder());
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "order(...)");
        this.inputByteBuffer = byteBufferOrder;
        TensorBuffer tensorBufferCreateFixedSize = TensorBuffer.createFixedSize(OmniTagModelProcessorKt.MODEL_INPUT_SHAPE, DataType.FLOAT32);
        Intrinsics.checkNotNullExpressionValue(tensorBufferCreateFixedSize, "createFixedSize(...)");
        this.inputFeature = tensorBufferCreateFixedSize;
        this.taskClassLists = MapsKt.mapOf(TuplesKt.to(PredictionTask.Location, CollectionsKt.listOf((Object[]) new String[]{"left_fender", "left_front", "left", "right_fender", "right", "right_front", "left_rear", "left_QP", "right_rear", "right_QP", "rear", "front", "NA"})), TuplesKt.to(PredictionTask.VehicleInfo, CollectionsKt.listOf((Object[]) new String[]{"license_plate", "document", "odometer", "vin", "fuel_gauge", "odometer_and_fuel", "odometer_and_vin", "NA"})), TuplesKt.to(PredictionTask.ZoomLevel, CollectionsKt.listOf((Object[]) new String[]{"very_zoom", "zoom", "full_view", "NA"})), TuplesKt.to(PredictionTask.InteriorPanel, CollectionsKt.listOf((Object[]) new String[]{"dashboard", "door_interior", "seat", "floor", "center_console", "steering_wheel", "headliner", "airbag", "oil_change_sticker", "headrest", "door_edge", "NA"})), TuplesKt.to(PredictionTask.OtherExteriorPanel, CollectionsKt.listOf((Object[]) new String[]{"roof", "wheel", "tire", "trunk_lid", "undercarriage", "off_vehicle_part", "engine", "windshield", "nameplate", "dash_plate", "NA"})), TuplesKt.to(PredictionTask.Relevancy, CollectionsKt.listOf((Object[]) new String[]{"false", "true"})), TuplesKt.to(PredictionTask.VisiblePanels, CollectionsKt.listOf((Object[]) new String[]{"right_rear_window", "hood", "left_front_window", "right_rear_door", "left_front_door", "left_taillight", "right_quarter", "right_aperture_panel", "front_windshield", "rear_windshield", "trunk_lid", "front_bumper", "left_fender", "right_fender", "left_wing_mirror", "right_wing_mirror", "right_rocker_panel", "roof", "right_front_window", "left_rear_door", "left_headlight", "right_front_door", "rear_bumper", "right_other_window", "right_headlight", "left_rear_wheel", "left_quarter", "left_other_window", "right_taillight", "lower_grille", "right_rear_wheel", "camper_shell", "left_rear_window", "left_front_wheel", "left_aperture_panel", "grille", "right_front_wheel", "left_rocker_panel"})));
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IOmniTagModelProcessor
    public OmniTagPredictionResult classify(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final Interpreter interpreter = AndroidAutoLabelAIModel.INSTANCE.getInterpreter();
        if (interpreter == null) {
            return new OmniTagPredictionResult((List) null, (OmniTagClassProbability) null, (OmniTagClassProbability) null, (List) null, (Map) null, 31, (DefaultConstructorMarker) null);
        }
        Bitmap bitmapCreateScaledBitmap = (bitmap.getWidth() == 256 && bitmap.getHeight() == 256) ? bitmap : Bitmap.createScaledBitmap(bitmap, 256, 256, true);
        try {
            int[] iArr = this.pixelScratch;
            if (iArr == null) {
                iArr = new int[65536];
                this.pixelScratch = iArr;
            }
            OmniTagModelProcessorKt.fillModelInputBuffer(bitmapCreateScaledBitmap, this.inputByteBuffer, iArr);
            this.inputFeature.loadBuffer(this.inputByteBuffer);
            final OutputPlan outputPlanOutputPlanFor = outputPlanFor(interpreter);
            TFLiteGpuThread.INSTANCE.runOn(interpreter, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.OmniTagModelProcessor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmniTagModelProcessor.classify$lambda$1(interpreter, this, outputPlanOutputPlanFor);
                }
            });
            return parsePredictions$androidApp(outputPlanOutputPlanFor.getTaskBuffers());
        } finally {
            if (bitmapCreateScaledBitmap != bitmap) {
                FusionAICameraViewKt.safeRecycle(bitmapCreateScaledBitmap);
            }
        }
    }

    static final Unit classify$lambda$1(Interpreter interpreter, OmniTagModelProcessor omniTagModelProcessor, OutputPlan outputPlan) {
        interpreter.runForMultipleInputsOutputs(new ByteBuffer[]{omniTagModelProcessor.inputFeature.getBuffer()}, outputPlan.getOutputMap());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    public final OmniTagPredictionResult parsePredictions$androidApp(Map<PredictionTask, float[]> taskOutputs) {
        String str;
        ArrayList arrayListEmptyList;
        T next;
        ArrayList arrayListListOf;
        T next2;
        Integer numArgMaxIndex;
        Float fFirstOrNull;
        OmniTagModelProcessor omniTagModelProcessor = this;
        Intrinsics.checkNotNullParameter(taskOutputs, "taskOutputs");
        float[] fArr = taskOutputs.get(PredictionTask.DamageScore);
        float fFloatValue = (fArr == null || (fFirstOrNull = ArraysKt.firstOrNull(fArr)) == null) ? -1.0f : fFirstOrNull.floatValue();
        float[] fArr2 = taskOutputs.get(PredictionTask.Relevancy);
        if (fArr2 == null || (numArgMaxIndex = OmniTagModelProcessorKt.argMaxIndex(fArr2)) == null) {
            str = null;
        } else {
            int iIntValue = numArgMaxIndex.intValue();
            List<String> list = omniTagModelProcessor.taskClassLists.get(PredictionTask.Relevancy);
            str = list != null ? (String) CollectionsKt.getOrNull(list, iIntValue) : null;
            if (str == null) {
                str = "";
            }
        }
        String str2 = str == null ? "" : str;
        float[] fArr3 = taskOutputs.get(PredictionTask.VisiblePanels);
        if (fArr3 != null) {
            List<Integer> listSelectMultiLabelIndices = omniTagModelProcessor.selectMultiLabelIndices(fArr3);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listSelectMultiLabelIndices.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                List<String> list2 = omniTagModelProcessor.taskClassLists.get(PredictionTask.VisiblePanels);
                String str3 = list2 != null ? (String) CollectionsKt.getOrNull(list2, iIntValue2) : null;
                if (str3 != null) {
                    arrayList.add(str3);
                }
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = null;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        List<String> list3 = arrayListEmptyList;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        List listEmptyList = CollectionsKt.emptyList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<PredictionTask, float[]> entry : taskOutputs.entrySet()) {
            if (entry.getKey() != PredictionTask.DamageScore) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap, new Comparator() { // from class: com.cccis.cccone.app.camera.fusionai.OmniTagModelProcessor$parsePredictions$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PredictionTask) t).getRawValue(), ((PredictionTask) t2).getRawValue());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = sortedMap.entrySet().iterator();
        List list4 = listEmptyList;
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            PredictionTask predictionTask = (PredictionTask) entry2.getKey();
            float[] fArr4 = (float[]) entry2.getValue();
            ArrayList arrayList3 = omniTagModelProcessor.taskClassLists.get(predictionTask);
            if (arrayList3 == null) {
                Intrinsics.checkNotNull(fArr4);
                IntRange indices = ArraysKt.getIndices(fArr4);
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
                Iterator<Integer> it3 = indices.iterator();
                while (it3.hasNext()) {
                    arrayList4.add("class_" + ((IntIterator) it3).nextInt());
                }
                arrayList3 = arrayList4;
            }
            List<String> list5 = arrayList3;
            IntRange intRangeUntil = RangesKt.until(0, Math.min(fArr4.length, list5.size()));
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it4 = intRangeUntil.iterator();
            while (it4.hasNext()) {
                int iNextInt = ((IntIterator) it4).nextInt();
                arrayList5.add(new OmniTagClassProbability(list5.get(iNextInt), fArr4[iNextInt]));
                it2 = it2;
            }
            Iterator it5 = it2;
            ArrayList arrayList6 = arrayList5;
            int i = predictionTask == null ? -1 : WhenMappings.$EnumSwitchMapping$0[predictionTask.ordinal()];
            if (i == 1) {
                Iterator it6 = arrayList6.iterator();
                if (it6.hasNext()) {
                    next = it6.next();
                    if (it6.hasNext()) {
                        float probability = ((OmniTagClassProbability) next).getProbability();
                        ?? r3 = next;
                        while (true) {
                            Object next3 = it6.next();
                            Iterator it7 = it6;
                            float probability2 = ((OmniTagClassProbability) next3).getProbability();
                            next = r3;
                            if (Float.compare(probability, probability2) < 0) {
                                probability = probability2;
                                next = next3;
                            }
                            if (!it7.hasNext()) {
                                break;
                            }
                            omniTagModelProcessor = this;
                            it6 = it7;
                            r3 = next;
                        }
                    }
                } else {
                    next = 0;
                }
                objectRef.element = next;
            } else if (i == 2) {
                Iterator it8 = arrayList6.iterator();
                if (it8.hasNext()) {
                    next2 = it8.next();
                    if (it8.hasNext()) {
                        float probability3 = ((OmniTagClassProbability) next2).getProbability();
                        ?? r5 = next2;
                        while (true) {
                            Object next4 = it8.next();
                            float probability4 = ((OmniTagClassProbability) next4).getProbability();
                            next2 = r5;
                            if (Float.compare(probability3, probability4) < 0) {
                                probability3 = probability4;
                                next2 = next4;
                            }
                            if (!it8.hasNext()) {
                                break;
                            }
                            r5 = next2;
                        }
                    }
                } else {
                    next2 = 0;
                }
                objectRef2.element = next2;
                list4 = arrayList6;
            }
            if (predictionTask == PredictionTask.VisiblePanels) {
                Intrinsics.checkNotNull(fArr4);
                List<Integer> listSelectMultiLabelIndices2 = omniTagModelProcessor.selectMultiLabelIndices(fArr4);
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSelectMultiLabelIndices2, 10));
                Iterator<T> it9 = listSelectMultiLabelIndices2.iterator();
                while (it9.hasNext()) {
                    int iIntValue3 = ((Number) it9.next()).intValue();
                    ArrayList arrayList8 = arrayList7;
                    OmniTagFramePrediction.Companion companion = OmniTagFramePrediction.INSTANCE;
                    String rawValue = predictionTask.getRawValue();
                    String str4 = (String) CollectionsKt.getOrNull(list5, iIntValue3);
                    if (str4 == null) {
                        str4 = "";
                    }
                    arrayList8.add(companion.create(rawValue, str4, (iIntValue3 < 0 || iIntValue3 >= fArr4.length) ? 0.0f : fArr4[iIntValue3], fFloatValue, str2, list3));
                    arrayList7 = arrayList8;
                }
                arrayListListOf = arrayList7;
            } else {
                ArrayList arrayList9 = new ArrayList();
                for (Object obj : arrayList6) {
                    OmniTagClassProbability omniTagClassProbability = (OmniTagClassProbability) obj;
                    if (predictionTask != PredictionTask.VehicleInfo) {
                        float probability5 = omniTagClassProbability.getProbability();
                        OmniTagThresholds.Companion companion2 = OmniTagThresholds.INSTANCE;
                        Intrinsics.checkNotNull(predictionTask);
                        if (probability5 >= companion2.floor(predictionTask)) {
                        }
                    }
                    arrayList9.add(obj);
                }
                List<OmniTagClassProbability> listSortedWith = CollectionsKt.sortedWith(arrayList9, new Comparator() { // from class: com.cccis.cccone.app.camera.fusionai.OmniTagModelProcessor$parsePredictions$lambda$4$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Float.valueOf(((OmniTagClassProbability) t2).getProbability()), Float.valueOf(((OmniTagClassProbability) t).getProbability()));
                    }
                });
                if (predictionTask == PredictionTask.VehicleInfo) {
                    listSortedWith = CollectionsKt.take(listSortedWith, 1);
                }
                OmniTagClassProbability omniTagClassProbability2 = (OmniTagClassProbability) CollectionsKt.firstOrNull((List) listSortedWith);
                if (omniTagClassProbability2 == null) {
                    arrayListListOf = CollectionsKt.emptyList();
                } else {
                    List<String> list6 = list3;
                    String str5 = str2;
                    float f = fFloatValue;
                    OmniTagFramePrediction omniTagFramePredictionCreate = OmniTagFramePrediction.INSTANCE.create(predictionTask.getRawValue(), omniTagClassProbability2.getClassName(), omniTagClassProbability2.getProbability(), listSortedWith, f, str5, list6);
                    fFloatValue = f;
                    str2 = str5;
                    list3 = list6;
                    arrayListListOf = CollectionsKt.listOf(omniTagFramePredictionCreate);
                }
            }
            CollectionsKt.addAll(arrayList2, arrayListListOf);
            omniTagModelProcessor = this;
            it2 = it5;
        }
        return new OmniTagPredictionResult(arrayList2, (OmniTagClassProbability) objectRef.element, (OmniTagClassProbability) objectRef2.element, list4, (Map) null, 16, (DefaultConstructorMarker) null);
    }

    @Override // com.cccis.cccone.app.camera.fusionai.IOmniTagModelProcessor
    public void warmUp() {
        Interpreter interpreter = AndroidAutoLabelAIModel.INSTANCE.getInterpreter();
        if (interpreter != null) {
            outputPlanFor(interpreter);
        }
    }

    private final OutputPlan outputPlanFor(Interpreter interpreter) {
        Pair<Interpreter, OutputPlan> pair = this.outputPlanCache;
        if (pair != null) {
            Interpreter interpreterComponent1 = pair.component1();
            OutputPlan outputPlanComponent2 = pair.component2();
            if (interpreterComponent1 == interpreter) {
                return outputPlanComponent2;
            }
        }
        OutputPlan outputPlanBuildOutputPlan = OmniTagModelProcessorKt.buildOutputPlan(interpreter);
        this.outputPlanCache = TuplesKt.to(interpreter, outputPlanBuildOutputPlan);
        return outputPlanBuildOutputPlan;
    }

    private final List<Integer> selectMultiLabelIndices(float[] probabilities) {
        ArrayList arrayList = new ArrayList(probabilities.length);
        int length = probabilities.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(TuplesKt.to(Integer.valueOf(i2), Float.valueOf(probabilities[i])));
            i++;
            i2++;
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.cccone.app.camera.fusionai.OmniTagModelProcessor$selectMultiLabelIndices$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Float) ((Pair) t2).getSecond(), (Float) ((Pair) t).getSecond());
            }
        });
        List arrayList2 = new ArrayList();
        for (Object obj : listSortedWith) {
            if (((Number) ((Pair) obj).getSecond()).floatValue() >= this.visiblePanelsThreshold) {
                arrayList2.add(obj);
            }
        }
        List listTake = arrayList2;
        if (listTake.isEmpty()) {
            listTake = CollectionsKt.take(listSortedWith, 1);
        }
        List list = listTake;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((Number) ((Pair) it.next()).getFirst()).intValue()));
        }
        return arrayList3;
    }
}
