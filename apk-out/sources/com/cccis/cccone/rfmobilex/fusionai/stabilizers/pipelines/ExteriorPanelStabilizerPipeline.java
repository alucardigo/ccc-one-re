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
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExteriorPanelStabilizerPipeline.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/ExteriorPanelStabilizerPipeline;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/IStabilizerPipeline;", "<init>", "()V", "classStabilizer", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/HysteresisVoteStabilizer;", "panelStabilizer", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/PanelStabilizer;", "candidates", "", "Lkotlin/Pair;", "", "", "prepare", "", "omniTagPredictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "clear", "step", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExteriorPanelStabilizerPipeline implements IStabilizerPipeline {
    private final HysteresisVoteStabilizer classStabilizer = new HysteresisVoteStabilizer(3, 0.08f, false);
    private final PanelStabilizer panelStabilizer = new PanelStabilizer(0, 1, null);
    private List<Pair<String, Float>> candidates = CollectionsKt.emptyList();

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public void prepare(OmniTagPredictionResult omniTagPredictionResult) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(omniTagPredictionResult, "omniTagPredictionResult");
        this.candidates = CollectionsKt.emptyList();
        OmniTagFramePrediction prediction = omniTagPredictionResult.getPrediction(PredictionTask.OtherExteriorPanel);
        if (prediction != null) {
            if (prediction.isConfidentNA()) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<OmniTagClassProbability> probabilities = prediction.getProbabilities();
                ArrayList arrayList = new ArrayList();
                for (Object obj : probabilities) {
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
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public void clear() {
        this.classStabilizer.reset();
        this.panelStabilizer.reset();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public StabilizerPipelineResult step() {
        String strStep = this.panelStabilizer.step(this.classStabilizer.step(this.candidates, false));
        Object obj = null;
        if (strStep == null) {
            return this.candidates.isEmpty() ? new StabilizerPipelineResult.Clear(null, 1, null) : StabilizerPipelineResult.Hold.INSTANCE;
        }
        PhotoPredictionClassification photoPredictionClassificationFromTaskLabel = PhotoPredictionClassification.INSTANCE.fromTaskLabel(PredictionTask.OtherExteriorPanel, strStep);
        if (photoPredictionClassificationFromTaskLabel == null) {
            return StabilizerPipelineResult.Hold.INSTANCE;
        }
        for (Object obj2 : this.candidates) {
            if (Intrinsics.areEqual(((Pair) obj2).getFirst(), strStep)) {
                obj = obj2;
                break;
            }
        }
        Pair pair = (Pair) obj;
        return new StabilizerPipelineResult.Stabilized(photoPredictionClassificationFromTaskLabel, pair != null ? ((Number) pair.getSecond()).floatValue() : 0.0f, null, null, false, 28, null);
    }
}
