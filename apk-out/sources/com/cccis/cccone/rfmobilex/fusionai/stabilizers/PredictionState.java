package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PredictionState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jw\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u000fHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/PredictionState;", "", "stabilizedLocation", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "locationConfidence", "", "stabilizedVehicleInfo", "vehicleInfoConfidence", "stabilizedExteriorPanel", "exteriorPanelConfidence", "stabilizedInteriorPanel", "interiorPanelConfidence", "fuelHint", "", "topTagTask", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FZLjava/lang/String;)V", "getStabilizedLocation", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getLocationConfidence", "()F", "getStabilizedVehicleInfo", "getVehicleInfoConfidence", "getStabilizedExteriorPanel", "getExteriorPanelConfidence", "getStabilizedInteriorPanel", "getInteriorPanelConfidence", "getFuelHint", "()Z", "getTopTagTask", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PredictionState {
    private final float exteriorPanelConfidence;
    private final boolean fuelHint;
    private final float interiorPanelConfidence;
    private final float locationConfidence;
    private final PhotoPredictionClassification stabilizedExteriorPanel;
    private final PhotoPredictionClassification stabilizedInteriorPanel;
    private final PhotoPredictionClassification stabilizedLocation;
    private final PhotoPredictionClassification stabilizedVehicleInfo;
    private final String topTagTask;
    private final float vehicleInfoConfidence;

    public PredictionState() {
        this(null, 0.0f, null, 0.0f, null, 0.0f, null, 0.0f, false, null, 1023, null);
    }

    public static /* synthetic */ PredictionState copy$default(PredictionState predictionState, PhotoPredictionClassification photoPredictionClassification, float f, PhotoPredictionClassification photoPredictionClassification2, float f2, PhotoPredictionClassification photoPredictionClassification3, float f3, PhotoPredictionClassification photoPredictionClassification4, float f4, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPredictionClassification = predictionState.stabilizedLocation;
        }
        if ((i & 2) != 0) {
            f = predictionState.locationConfidence;
        }
        if ((i & 4) != 0) {
            photoPredictionClassification2 = predictionState.stabilizedVehicleInfo;
        }
        if ((i & 8) != 0) {
            f2 = predictionState.vehicleInfoConfidence;
        }
        if ((i & 16) != 0) {
            photoPredictionClassification3 = predictionState.stabilizedExteriorPanel;
        }
        if ((i & 32) != 0) {
            f3 = predictionState.exteriorPanelConfidence;
        }
        if ((i & 64) != 0) {
            photoPredictionClassification4 = predictionState.stabilizedInteriorPanel;
        }
        if ((i & 128) != 0) {
            f4 = predictionState.interiorPanelConfidence;
        }
        if ((i & 256) != 0) {
            z = predictionState.fuelHint;
        }
        if ((i & 512) != 0) {
            str = predictionState.topTagTask;
        }
        boolean z2 = z;
        String str2 = str;
        PhotoPredictionClassification photoPredictionClassification5 = photoPredictionClassification4;
        float f5 = f4;
        PhotoPredictionClassification photoPredictionClassification6 = photoPredictionClassification3;
        float f6 = f3;
        return predictionState.copy(photoPredictionClassification, f, photoPredictionClassification2, f2, photoPredictionClassification6, f6, photoPredictionClassification5, f5, z2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoPredictionClassification getStabilizedLocation() {
        return this.stabilizedLocation;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTopTagTask() {
        return this.topTagTask;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getLocationConfidence() {
        return this.locationConfidence;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoPredictionClassification getStabilizedVehicleInfo() {
        return this.stabilizedVehicleInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getVehicleInfoConfidence() {
        return this.vehicleInfoConfidence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhotoPredictionClassification getStabilizedExteriorPanel() {
        return this.stabilizedExteriorPanel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getExteriorPanelConfidence() {
        return this.exteriorPanelConfidence;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PhotoPredictionClassification getStabilizedInteriorPanel() {
        return this.stabilizedInteriorPanel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getInteriorPanelConfidence() {
        return this.interiorPanelConfidence;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getFuelHint() {
        return this.fuelHint;
    }

    public final PredictionState copy(PhotoPredictionClassification stabilizedLocation, float locationConfidence, PhotoPredictionClassification stabilizedVehicleInfo, float vehicleInfoConfidence, PhotoPredictionClassification stabilizedExteriorPanel, float exteriorPanelConfidence, PhotoPredictionClassification stabilizedInteriorPanel, float interiorPanelConfidence, boolean fuelHint, String topTagTask) {
        return new PredictionState(stabilizedLocation, locationConfidence, stabilizedVehicleInfo, vehicleInfoConfidence, stabilizedExteriorPanel, exteriorPanelConfidence, stabilizedInteriorPanel, interiorPanelConfidence, fuelHint, topTagTask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PredictionState)) {
            return false;
        }
        PredictionState predictionState = (PredictionState) other;
        return this.stabilizedLocation == predictionState.stabilizedLocation && Float.compare(this.locationConfidence, predictionState.locationConfidence) == 0 && this.stabilizedVehicleInfo == predictionState.stabilizedVehicleInfo && Float.compare(this.vehicleInfoConfidence, predictionState.vehicleInfoConfidence) == 0 && this.stabilizedExteriorPanel == predictionState.stabilizedExteriorPanel && Float.compare(this.exteriorPanelConfidence, predictionState.exteriorPanelConfidence) == 0 && this.stabilizedInteriorPanel == predictionState.stabilizedInteriorPanel && Float.compare(this.interiorPanelConfidence, predictionState.interiorPanelConfidence) == 0 && this.fuelHint == predictionState.fuelHint && Intrinsics.areEqual(this.topTagTask, predictionState.topTagTask);
    }

    public int hashCode() {
        PhotoPredictionClassification photoPredictionClassification = this.stabilizedLocation;
        int iHashCode = (((photoPredictionClassification == null ? 0 : photoPredictionClassification.hashCode()) * 31) + Float.hashCode(this.locationConfidence)) * 31;
        PhotoPredictionClassification photoPredictionClassification2 = this.stabilizedVehicleInfo;
        int iHashCode2 = (((iHashCode + (photoPredictionClassification2 == null ? 0 : photoPredictionClassification2.hashCode())) * 31) + Float.hashCode(this.vehicleInfoConfidence)) * 31;
        PhotoPredictionClassification photoPredictionClassification3 = this.stabilizedExteriorPanel;
        int iHashCode3 = (((iHashCode2 + (photoPredictionClassification3 == null ? 0 : photoPredictionClassification3.hashCode())) * 31) + Float.hashCode(this.exteriorPanelConfidence)) * 31;
        PhotoPredictionClassification photoPredictionClassification4 = this.stabilizedInteriorPanel;
        int iHashCode4 = (((((iHashCode3 + (photoPredictionClassification4 == null ? 0 : photoPredictionClassification4.hashCode())) * 31) + Float.hashCode(this.interiorPanelConfidence)) * 31) + Boolean.hashCode(this.fuelHint)) * 31;
        String str = this.topTagTask;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PredictionState(stabilizedLocation=" + this.stabilizedLocation + ", locationConfidence=" + this.locationConfidence + ", stabilizedVehicleInfo=" + this.stabilizedVehicleInfo + ", vehicleInfoConfidence=" + this.vehicleInfoConfidence + ", stabilizedExteriorPanel=" + this.stabilizedExteriorPanel + ", exteriorPanelConfidence=" + this.exteriorPanelConfidence + ", stabilizedInteriorPanel=" + this.stabilizedInteriorPanel + ", interiorPanelConfidence=" + this.interiorPanelConfidence + ", fuelHint=" + this.fuelHint + ", topTagTask=" + this.topTagTask + ")";
    }

    public PredictionState(PhotoPredictionClassification photoPredictionClassification, float f, PhotoPredictionClassification photoPredictionClassification2, float f2, PhotoPredictionClassification photoPredictionClassification3, float f3, PhotoPredictionClassification photoPredictionClassification4, float f4, boolean z, String str) {
        this.stabilizedLocation = photoPredictionClassification;
        this.locationConfidence = f;
        this.stabilizedVehicleInfo = photoPredictionClassification2;
        this.vehicleInfoConfidence = f2;
        this.stabilizedExteriorPanel = photoPredictionClassification3;
        this.exteriorPanelConfidence = f3;
        this.stabilizedInteriorPanel = photoPredictionClassification4;
        this.interiorPanelConfidence = f4;
        this.fuelHint = z;
        this.topTagTask = str;
    }

    public /* synthetic */ PredictionState(PhotoPredictionClassification photoPredictionClassification, float f, PhotoPredictionClassification photoPredictionClassification2, float f2, PhotoPredictionClassification photoPredictionClassification3, float f3, PhotoPredictionClassification photoPredictionClassification4, float f4, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : photoPredictionClassification, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? null : photoPredictionClassification2, (i & 8) != 0 ? 0.0f : f2, (i & 16) != 0 ? null : photoPredictionClassification3, (i & 32) != 0 ? 0.0f : f3, (i & 64) != 0 ? null : photoPredictionClassification4, (i & 128) != 0 ? 0.0f : f4, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : str);
    }

    public final PhotoPredictionClassification getStabilizedLocation() {
        return this.stabilizedLocation;
    }

    public final float getLocationConfidence() {
        return this.locationConfidence;
    }

    public final PhotoPredictionClassification getStabilizedVehicleInfo() {
        return this.stabilizedVehicleInfo;
    }

    public final float getVehicleInfoConfidence() {
        return this.vehicleInfoConfidence;
    }

    public final PhotoPredictionClassification getStabilizedExteriorPanel() {
        return this.stabilizedExteriorPanel;
    }

    public final float getExteriorPanelConfidence() {
        return this.exteriorPanelConfidence;
    }

    public final PhotoPredictionClassification getStabilizedInteriorPanel() {
        return this.stabilizedInteriorPanel;
    }

    public final float getInteriorPanelConfidence() {
        return this.interiorPanelConfidence;
    }

    public final boolean getFuelHint() {
        return this.fuelHint;
    }

    public final String getTopTagTask() {
        return this.topTagTask;
    }
}
