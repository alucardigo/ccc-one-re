package com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagClassProbability;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.HysteresisVoteStabilizer;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.PanelStabilizer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.util.PhotoClassificationUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleInfoStabilizerPipeline.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0002R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/VehicleInfoStabilizerPipeline;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/IStabilizerPipeline;", "<init>", "()V", "candidates", "", "Lkotlin/Pair;", "", "", "fuelHint", "", "omniTagPredictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "classStabilizer", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/HysteresisVoteStabilizer;", "panelStabilizer", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/PanelStabilizer;", "prepare", "", "clear", "step", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "odometerFamilyResult", "heldClass", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleInfoStabilizerPipeline implements IStabilizerPipeline {
    private boolean fuelHint;
    private OmniTagPredictionResult omniTagPredictionResult;
    private List<Pair<String, Float>> candidates = CollectionsKt.emptyList();
    private final HysteresisVoteStabilizer classStabilizer = new HysteresisVoteStabilizer(3, 0.08f, false);
    private final PanelStabilizer panelStabilizer = new PanelStabilizer(0, 1, null);

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public void prepare(OmniTagPredictionResult omniTagPredictionResult) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(omniTagPredictionResult, "omniTagPredictionResult");
        this.omniTagPredictionResult = omniTagPredictionResult;
        this.candidates = CollectionsKt.emptyList();
        OmniTagFramePrediction prediction = omniTagPredictionResult.getPrediction(PredictionTask.VehicleInfo);
        if (prediction != null) {
            if (prediction.isConfidentNA()) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<OmniTagClassProbability> rawVehicleInfoAll = omniTagPredictionResult.getRawVehicleInfoAll();
                ArrayList arrayList = new ArrayList();
                for (Object obj : rawVehicleInfoAll) {
                    if (!PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(((OmniTagClassProbability) obj).getClassName())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<OmniTagClassProbability> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (OmniTagClassProbability omniTagClassProbability : arrayList2) {
                    arrayList3.add(TuplesKt.to(omniTagClassProbability.getClassName(), Float.valueOf(omniTagClassProbability.getProbability())));
                }
                arrayListEmptyList = arrayList3;
            }
            this.candidates = arrayListEmptyList;
        }
        this.fuelHint = omniTagPredictionResult.predictsFuel();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public void clear() {
        this.classStabilizer.reset();
        this.panelStabilizer.reset();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public StabilizerPipelineResult step() {
        PhotoPredictionClassification photoPredictionClassification;
        List<OmniTagClassProbability> rawVehicleInfoAll;
        String strStep = this.panelStabilizer.step(this.classStabilizer.step(this.candidates, false));
        ArrayList arrayListEmptyList = null;
        if (this.fuelHint) {
            OmniTagPredictionResult omniTagPredictionResult = this.omniTagPredictionResult;
            if (omniTagPredictionResult != null && (rawVehicleInfoAll = omniTagPredictionResult.getRawVehicleInfoAll()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : rawVehicleInfoAll) {
                    if (OmniTagPredictionResult.INSTANCE.getFUEL_TRIGGER_CLASSES().contains(((OmniTagClassProbability) obj).getClassName())) {
                        arrayList.add(obj);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            OmniTagPredictionResult omniTagPredictionResult2 = this.omniTagPredictionResult;
            if (omniTagPredictionResult2 != null && omniTagPredictionResult2.predictsOdometer()) {
                photoPredictionClassification = PhotoPredictionClassification.OdometerAndFuelGauge;
            } else {
                photoPredictionClassification = PhotoPredictionClassification.FuelGauge;
            }
            PhotoPredictionClassification photoPredictionClassification2 = photoPredictionClassification;
            Iterator it = ((Iterable) arrayListEmptyList).iterator();
            float probability = 0.0f;
            while (it.hasNext()) {
                probability += ((OmniTagClassProbability) it.next()).getProbability();
            }
            return new StabilizerPipelineResult.Stabilized(photoPredictionClassification2, probability, null, null, false, 28, null);
        }
        StabilizerPipelineResult stabilizerPipelineResultOdometerFamilyResult = odometerFamilyResult(strStep);
        if (stabilizerPipelineResultOdometerFamilyResult != null) {
            return stabilizerPipelineResultOdometerFamilyResult;
        }
        if (strStep == null) {
            return this.candidates.isEmpty() ? new StabilizerPipelineResult.Clear(null, 1, null) : StabilizerPipelineResult.Hold.INSTANCE;
        }
        PhotoPredictionClassification photoPredictionClassificationFromTaskLabel = PhotoPredictionClassification.INSTANCE.fromTaskLabel(PredictionTask.VehicleInfo, strStep);
        if (photoPredictionClassificationFromTaskLabel == null) {
            return StabilizerPipelineResult.Hold.INSTANCE;
        }
        for (Object obj2 : this.candidates) {
            if (Intrinsics.areEqual(((Pair) obj2).getFirst(), strStep)) {
                arrayListEmptyList = obj2;
                break;
            }
        }
        Pair pair = (Pair) arrayListEmptyList;
        return new StabilizerPipelineResult.Stabilized(photoPredictionClassificationFromTaskLabel, pair != null ? ((Number) pair.getSecond()).floatValue() : 0.0f, null, null, false, 28, null);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x0151  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    private final StabilizerPipelineResult odometerFamilyResult(String heldClass) {
        List<OmniTagClassProbability> rawVehicleInfoAll;
        OmniTagPredictionResult omniTagPredictionResult;
        Float fValueOf;
        Iterator it;
        Object next;
        float probability;
        Object next2;
        float probability2;
        OmniTagClassProbability omniTagClassProbability;
        OmniTagPredictionResult omniTagPredictionResult2 = this.omniTagPredictionResult;
        if (omniTagPredictionResult2 != null && (rawVehicleInfoAll = omniTagPredictionResult2.getRawVehicleInfoAll()) != null && (omniTagPredictionResult = this.omniTagPredictionResult) != null && omniTagPredictionResult.predictsOdometer()) {
            List<OmniTagClassProbability> list = rawVehicleInfoAll;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (OmniTagPredictionResult.INSTANCE.getODOMETER_TRIGGER_CLASSES().contains(((OmniTagClassProbability) obj).getClassName())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            Iterator it2 = arrayList2.iterator();
            float probability3 = 0.0f;
            while (it2.hasNext()) {
                probability3 += ((OmniTagClassProbability) it2.next()).getProbability();
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                OmniTagClassProbability omniTagClassProbability2 = (OmniTagClassProbability) obj2;
                if (!OmniTagPredictionResult.INSTANCE.getODOMETER_TRIGGER_CLASSES().contains(omniTagClassProbability2.getClassName()) && !PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(omniTagClassProbability2.getClassName())) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                float probability4 = ((OmniTagClassProbability) it3.next()).getProbability();
                while (it3.hasNext()) {
                    probability4 = Math.max(probability4, ((OmniTagClassProbability) it3.next()).getProbability());
                }
                fValueOf = Float.valueOf(probability4);
            } else {
                fValueOf = null;
            }
            if (probability3 < (fValueOf != null ? fValueOf.floatValue() : 0.0f)) {
                return null;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (!Intrinsics.areEqual(((OmniTagClassProbability) obj3).getClassName(), "odometer_and_fuel")) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = arrayList4;
            if (heldClass != null) {
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(((OmniTagClassProbability) it4.next()).getClassName());
                }
                if (!arrayList7.contains(heldClass)) {
                    heldClass = null;
                }
                if (heldClass == null) {
                    it = arrayList5.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            probability = ((OmniTagClassProbability) next).getProbability();
                            do {
                                next2 = it.next();
                                probability2 = ((OmniTagClassProbability) next2).getProbability();
                                if (Float.compare(probability, probability2) < 0) {
                                    next = next2;
                                    probability = probability2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    omniTagClassProbability = (OmniTagClassProbability) next;
                    if (omniTagClassProbability != null) {
                        heldClass = omniTagClassProbability.getClassName();
                    }
                }
            } else {
                it = arrayList5.iterator();
                if (it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        probability = ((OmniTagClassProbability) next).getProbability();
                        do {
                            next2 = it.next();
                            probability2 = ((OmniTagClassProbability) next2).getProbability();
                            if (Float.compare(probability, probability2) < 0) {
                                next = next2;
                                probability = probability2;
                            }
                        } while (it.hasNext());
                    }
                }
                omniTagClassProbability = (OmniTagClassProbability) next;
                if (omniTagClassProbability != null) {
                    heldClass = omniTagClassProbability.getClassName();
                }
            }
            PhotoPredictionClassification photoPredictionClassificationFromTaskLabel = PhotoPredictionClassification.INSTANCE.fromTaskLabel(PredictionTask.VehicleInfo, heldClass);
            if (photoPredictionClassificationFromTaskLabel == null) {
                return null;
            }
            return new StabilizerPipelineResult.Stabilized(photoPredictionClassificationFromTaskLabel, probability3, null, null, false, 28, null);
        }
        return null;
    }
}
