package com.cccis.cccone.views.workFile.areas.vehicle;

import com.cccis.cccone.views.workFile.areas.vehicle.controls.PointOfImpactIndicator;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleViewEvents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowPoiBottomSheet;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/VehicleViewEvent;", "indicator", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;)V", "getIndicator", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowPoiBottomSheet extends VehicleViewEvent {
    public static final int $stable = 0;
    private final PointOfImpactIndicator indicator;

    public static /* synthetic */ ShowPoiBottomSheet copy$default(ShowPoiBottomSheet showPoiBottomSheet, PointOfImpactIndicator pointOfImpactIndicator, int i, Object obj) {
        if ((i & 1) != 0) {
            pointOfImpactIndicator = showPoiBottomSheet.indicator;
        }
        return showPoiBottomSheet.copy(pointOfImpactIndicator);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointOfImpactIndicator getIndicator() {
        return this.indicator;
    }

    public final ShowPoiBottomSheet copy(PointOfImpactIndicator indicator) {
        return new ShowPoiBottomSheet(indicator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShowPoiBottomSheet) && this.indicator == ((ShowPoiBottomSheet) other).indicator;
    }

    public int hashCode() {
        PointOfImpactIndicator pointOfImpactIndicator = this.indicator;
        if (pointOfImpactIndicator == null) {
            return 0;
        }
        return pointOfImpactIndicator.hashCode();
    }

    public String toString() {
        return "ShowPoiBottomSheet(indicator=" + this.indicator + ")";
    }

    public ShowPoiBottomSheet(PointOfImpactIndicator pointOfImpactIndicator) {
        super(null);
        this.indicator = pointOfImpactIndicator;
    }

    public final PointOfImpactIndicator getIndicator() {
        return this.indicator;
    }
}
