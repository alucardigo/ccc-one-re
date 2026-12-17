package com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines;

import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagClassProbability;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.VehiclePanel;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.IGraphDistanceProviding;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.LateralBelief;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.LocationAnchorVote;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.LocationStabilizer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.util.PhotoClassificationUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationStabilizerPipeline.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/LocationStabilizerPipeline;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/IStabilizerPipeline;", "graph", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;)V", "isVeryZoomed", "", "rawLocationClass", "", "confirmedLocationClass", "beliefSide", "rawPanels", "", "locationConfidence", "", "locationStabilizer", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationStabilizer;", "locationAnchorVote", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationAnchorVote;", "lateralBelief", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LateralBelief;", "lastLateralBeliefSide", "omniTagPredictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "prepare", "", "clear", "step", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationStabilizerPipeline implements IStabilizerPipeline {
    private String beliefSide;
    private String confirmedLocationClass;
    private boolean isVeryZoomed;
    private String lastLateralBeliefSide;
    private final LateralBelief lateralBelief;
    private final LocationAnchorVote locationAnchorVote;
    private float locationConfidence;
    private final LocationStabilizer locationStabilizer;
    private OmniTagPredictionResult omniTagPredictionResult;
    private String rawLocationClass;
    private List<String> rawPanels;

    public LocationStabilizerPipeline(IGraphDistanceProviding graph) {
        Intrinsics.checkNotNullParameter(graph, "graph");
        this.rawPanels = CollectionsKt.emptyList();
        this.locationStabilizer = new LocationStabilizer(graph, null, 2, null);
        this.locationAnchorVote = new LocationAnchorVote(3);
        this.lateralBelief = new LateralBelief(0.0f, 0.0f, 3, null);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public void prepare(OmniTagPredictionResult omniTagPredictionResult) {
        String className;
        Object next;
        String strUpdate;
        Intrinsics.checkNotNullParameter(omniTagPredictionResult, "omniTagPredictionResult");
        this.omniTagPredictionResult = omniTagPredictionResult;
        Iterator<T> it = omniTagPredictionResult.getHeads().iterator();
        do {
            className = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((OmniTagFramePrediction) next).getTask() != PredictionTask.Location);
        OmniTagFramePrediction omniTagFramePrediction = (OmniTagFramePrediction) next;
        OmniTagClassProbability omniTagClassProbabilityResolvedTop = omniTagFramePrediction != null ? omniTagFramePrediction.resolvedTop() : null;
        if (!(omniTagClassProbabilityResolvedTop != null ? PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(omniTagClassProbabilityResolvedTop.getClassName()) : false) && omniTagClassProbabilityResolvedTop != null) {
            className = omniTagClassProbabilityResolvedTop.getClassName();
        }
        this.rawLocationClass = className;
        this.locationConfidence = omniTagClassProbabilityResolvedTop != null ? omniTagClassProbabilityResolvedTop.getProbability() : 0.0f;
        List<OmniTagFramePrediction> heads = omniTagPredictionResult.getHeads();
        ArrayList arrayList = new ArrayList();
        for (Object obj : heads) {
            if (((OmniTagFramePrediction) obj).getTask() == PredictionTask.VisiblePanels) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List<VehiclePanel> vehiclePanels = ((OmniTagFramePrediction) it2.next()).getVehiclePanels();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(vehiclePanels, 10));
            Iterator<T> it3 = vehiclePanels.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((VehiclePanel) it3.next()).getRawLabel());
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        this.rawPanels = CollectionsKt.distinct(arrayList2);
        LocationAnchorVote locationAnchorVote = this.locationAnchorVote;
        String str = this.rawLocationClass;
        if (str == null) {
            str = Strings.UNKNOWN_STRING;
        }
        this.confirmedLocationClass = locationAnchorVote.vote(str);
        Map<String, Float> panelSegAreas = omniTagPredictionResult.getPanelSegAreas();
        if (panelSegAreas != null) {
            strUpdate = this.lateralBelief.update(panelSegAreas);
            this.lastLateralBeliefSide = strUpdate;
        } else {
            strUpdate = this.lastLateralBeliefSide;
        }
        this.beliefSide = strUpdate;
        this.isVeryZoomed = omniTagPredictionResult.isVeryZoom();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public void clear() {
        this.locationStabilizer.reset();
        this.locationAnchorVote.reset();
        this.lateralBelief.reset();
        this.lastLateralBeliefSide = null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.IStabilizerPipeline
    public StabilizerPipelineResult step() {
        PhotoPredictionClassification photoPredictionClassification;
        PhotoPredictionClassification photoPredictionClassificationFromTaskLabel;
        String coarseSide;
        LocationStabilizer locationStabilizer = this.locationStabilizer;
        String str = this.confirmedLocationClass;
        if (str == null) {
            str = Strings.UNKNOWN_STRING;
        }
        LocationStabilizer.Output outputStep = locationStabilizer.step(str, this.locationConfidence, this.rawPanels, this.beliefSide, this.isVeryZoomed);
        PhotoPredictionClassification photoPredictionClassification2 = null;
        if (outputStep.getWasHeld()) {
            photoPredictionClassificationFromTaskLabel = PhotoPredictionClassification.INSTANCE.fromTaskLabel(PredictionTask.Location, outputStep.getLocation());
        } else {
            if (this.confirmedLocationClass != null) {
                PhotoPredictionClassification.Companion companion = PhotoPredictionClassification.INSTANCE;
                PredictionTask predictionTask = PredictionTask.Location;
                String str2 = this.confirmedLocationClass;
                Intrinsics.checkNotNull(str2);
                photoPredictionClassificationFromTaskLabel = companion.fromTaskLabel(predictionTask, str2);
            } else {
                photoPredictionClassification = null;
            }
            if (photoPredictionClassification != null) {
                return new StabilizerPipelineResult.Stabilized(photoPredictionClassification, this.locationConfidence, this.rawPanels, null, false, 24, null);
            }
            if (outputStep.getCoarseSide() != null) {
                return this.rawLocationClass == null ? new StabilizerPipelineResult.Clear(null, 1, null) : StabilizerPipelineResult.Hold.INSTANCE;
            }
            coarseSide = outputStep.getCoarseSide();
            if (Intrinsics.areEqual(coarseSide, "left")) {
                photoPredictionClassification2 = PhotoPredictionClassification.Left;
            } else if (Intrinsics.areEqual(coarseSide, "right")) {
                photoPredictionClassification2 = PhotoPredictionClassification.Right;
            }
            return new StabilizerPipelineResult.CoarseUpdate(photoPredictionClassification2);
        }
        photoPredictionClassification = photoPredictionClassificationFromTaskLabel;
        if (photoPredictionClassification != null) {
            return new StabilizerPipelineResult.Stabilized(photoPredictionClassification, this.locationConfidence, this.rawPanels, null, false, 24, null);
        }
        if (outputStep.getCoarseSide() != null) {
            if (this.rawLocationClass == null) {
            }
        }
        coarseSide = outputStep.getCoarseSide();
        if (Intrinsics.areEqual(coarseSide, "left")) {
            photoPredictionClassification2 = PhotoPredictionClassification.Left;
        } else if (Intrinsics.areEqual(coarseSide, "right")) {
            photoPredictionClassification2 = PhotoPredictionClassification.Right;
        }
        return new StabilizerPipelineResult.CoarseUpdate(photoPredictionClassification2);
    }
}
