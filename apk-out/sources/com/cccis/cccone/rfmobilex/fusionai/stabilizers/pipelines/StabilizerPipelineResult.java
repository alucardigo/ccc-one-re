package com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.DistancePosition;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StabilizerPipelineResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "", "<init>", "()V", "Stabilized", "CoarseUpdate", "Clear", "Hold", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Clear;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$CoarseUpdate;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Hold;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Stabilized;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StabilizerPipelineResult {
    public /* synthetic */ StabilizerPipelineResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: StabilizerPipelineResult.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\fHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Stabilized;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "classification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "confidence", "", "visiblePanels", "", "", "distancePosition", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "isMultiPredictionPending", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLjava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;Z)V", "getClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getConfidence", "()F", "getVisiblePanels", "()Ljava/util/List;", "getDistancePosition", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Stabilized extends StabilizerPipelineResult {
        private final PhotoPredictionClassification classification;
        private final float confidence;
        private final DistancePosition distancePosition;
        private final boolean isMultiPredictionPending;
        private final List<String> visiblePanels;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Stabilized copy$default(Stabilized stabilized, PhotoPredictionClassification photoPredictionClassification, float f, List list, DistancePosition distancePosition, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                photoPredictionClassification = stabilized.classification;
            }
            if ((i & 2) != 0) {
                f = stabilized.confidence;
            }
            if ((i & 4) != 0) {
                list = stabilized.visiblePanels;
            }
            if ((i & 8) != 0) {
                distancePosition = stabilized.distancePosition;
            }
            if ((i & 16) != 0) {
                z = stabilized.isMultiPredictionPending;
            }
            boolean z2 = z;
            List list2 = list;
            return stabilized.copy(photoPredictionClassification, f, list2, distancePosition, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoPredictionClassification getClassification() {
            return this.classification;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getConfidence() {
            return this.confidence;
        }

        public final List<String> component3() {
            return this.visiblePanels;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DistancePosition getDistancePosition() {
            return this.distancePosition;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsMultiPredictionPending() {
            return this.isMultiPredictionPending;
        }

        public final Stabilized copy(PhotoPredictionClassification classification, float confidence, List<String> visiblePanels, DistancePosition distancePosition, boolean isMultiPredictionPending) {
            Intrinsics.checkNotNullParameter(classification, "classification");
            Intrinsics.checkNotNullParameter(visiblePanels, "visiblePanels");
            return new Stabilized(classification, confidence, visiblePanels, distancePosition, isMultiPredictionPending);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Stabilized)) {
                return false;
            }
            Stabilized stabilized = (Stabilized) other;
            return this.classification == stabilized.classification && Float.compare(this.confidence, stabilized.confidence) == 0 && Intrinsics.areEqual(this.visiblePanels, stabilized.visiblePanels) && this.distancePosition == stabilized.distancePosition && this.isMultiPredictionPending == stabilized.isMultiPredictionPending;
        }

        public int hashCode() {
            int iHashCode = ((((this.classification.hashCode() * 31) + Float.hashCode(this.confidence)) * 31) + this.visiblePanels.hashCode()) * 31;
            DistancePosition distancePosition = this.distancePosition;
            return ((iHashCode + (distancePosition == null ? 0 : distancePosition.hashCode())) * 31) + Boolean.hashCode(this.isMultiPredictionPending);
        }

        public String toString() {
            return "Stabilized(classification=" + this.classification + ", confidence=" + this.confidence + ", visiblePanels=" + this.visiblePanels + ", distancePosition=" + this.distancePosition + ", isMultiPredictionPending=" + this.isMultiPredictionPending + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stabilized(PhotoPredictionClassification classification, float f, List<String> visiblePanels, DistancePosition distancePosition, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(classification, "classification");
            Intrinsics.checkNotNullParameter(visiblePanels, "visiblePanels");
            this.classification = classification;
            this.confidence = f;
            this.visiblePanels = visiblePanels;
            this.distancePosition = distancePosition;
            this.isMultiPredictionPending = z;
        }

        public final PhotoPredictionClassification getClassification() {
            return this.classification;
        }

        public final float getConfidence() {
            return this.confidence;
        }

        public /* synthetic */ Stabilized(PhotoPredictionClassification photoPredictionClassification, float f, List list, DistancePosition distancePosition, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(photoPredictionClassification, f, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : distancePosition, (i & 16) != 0 ? false : z);
        }

        public final List<String> getVisiblePanels() {
            return this.visiblePanels;
        }

        public final DistancePosition getDistancePosition() {
            return this.distancePosition;
        }

        public final boolean isMultiPredictionPending() {
            return this.isMultiPredictionPending;
        }
    }

    private StabilizerPipelineResult() {
    }

    /* JADX INFO: compiled from: StabilizerPipelineResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$CoarseUpdate;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "classification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;)V", "getClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CoarseUpdate extends StabilizerPipelineResult {
        private final PhotoPredictionClassification classification;

        public static /* synthetic */ CoarseUpdate copy$default(CoarseUpdate coarseUpdate, PhotoPredictionClassification photoPredictionClassification, int i, Object obj) {
            if ((i & 1) != 0) {
                photoPredictionClassification = coarseUpdate.classification;
            }
            return coarseUpdate.copy(photoPredictionClassification);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoPredictionClassification getClassification() {
            return this.classification;
        }

        public final CoarseUpdate copy(PhotoPredictionClassification classification) {
            return new CoarseUpdate(classification);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CoarseUpdate) && this.classification == ((CoarseUpdate) other).classification;
        }

        public int hashCode() {
            PhotoPredictionClassification photoPredictionClassification = this.classification;
            if (photoPredictionClassification == null) {
                return 0;
            }
            return photoPredictionClassification.hashCode();
        }

        public String toString() {
            return "CoarseUpdate(classification=" + this.classification + ")";
        }

        public CoarseUpdate(PhotoPredictionClassification photoPredictionClassification) {
            super(null);
            this.classification = photoPredictionClassification;
        }

        public final PhotoPredictionClassification getClassification() {
            return this.classification;
        }
    }

    /* JADX INFO: compiled from: StabilizerPipelineResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Clear;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "distancePosition", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;)V", "getDistancePosition", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Clear extends StabilizerPipelineResult {
        private final DistancePosition distancePosition;

        /* JADX WARN: Multi-variable type inference failed */
        public Clear() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Clear copy$default(Clear clear, DistancePosition distancePosition, int i, Object obj) {
            if ((i & 1) != 0) {
                distancePosition = clear.distancePosition;
            }
            return clear.copy(distancePosition);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DistancePosition getDistancePosition() {
            return this.distancePosition;
        }

        public final Clear copy(DistancePosition distancePosition) {
            return new Clear(distancePosition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Clear) && this.distancePosition == ((Clear) other).distancePosition;
        }

        public int hashCode() {
            DistancePosition distancePosition = this.distancePosition;
            if (distancePosition == null) {
                return 0;
            }
            return distancePosition.hashCode();
        }

        public String toString() {
            return "Clear(distancePosition=" + this.distancePosition + ")";
        }

        public Clear(DistancePosition distancePosition) {
            super(null);
            this.distancePosition = distancePosition;
        }

        public /* synthetic */ Clear(DistancePosition distancePosition, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : distancePosition);
        }

        public final DistancePosition getDistancePosition() {
            return this.distancePosition;
        }
    }

    /* JADX INFO: compiled from: StabilizerPipelineResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Hold;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "<init>", "()V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Hold extends StabilizerPipelineResult {
        public static final Hold INSTANCE = new Hold();

        private Hold() {
            super(null);
        }
    }
}
