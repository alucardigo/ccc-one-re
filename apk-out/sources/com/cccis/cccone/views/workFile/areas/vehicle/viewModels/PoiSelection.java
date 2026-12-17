package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.PointOfImpactIndicator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehiclePointOfImpactViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PoiSelection;", "", TypedValues.Custom.S_COLOR, "", "name", "", "indicator", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "<init>", "(ILjava/lang/String;Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;)V", "getColor", "()I", "getName", "()Ljava/lang/String;", "getIndicator", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiSelection {
    public static final int $stable = 0;
    private final int color;
    private final PointOfImpactIndicator indicator;
    private final String name;

    public static /* synthetic */ PoiSelection copy$default(PoiSelection poiSelection, int i, String str, PointOfImpactIndicator pointOfImpactIndicator, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = poiSelection.color;
        }
        if ((i2 & 2) != 0) {
            str = poiSelection.name;
        }
        if ((i2 & 4) != 0) {
            pointOfImpactIndicator = poiSelection.indicator;
        }
        return poiSelection.copy(i, str, pointOfImpactIndicator);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointOfImpactIndicator getIndicator() {
        return this.indicator;
    }

    public final PoiSelection copy(int color, String name, PointOfImpactIndicator indicator) {
        return new PoiSelection(color, name, indicator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiSelection)) {
            return false;
        }
        PoiSelection poiSelection = (PoiSelection) other;
        return this.color == poiSelection.color && Intrinsics.areEqual(this.name, poiSelection.name) && this.indicator == poiSelection.indicator;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.color) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PointOfImpactIndicator pointOfImpactIndicator = this.indicator;
        return iHashCode2 + (pointOfImpactIndicator != null ? pointOfImpactIndicator.hashCode() : 0);
    }

    public String toString() {
        return "PoiSelection(color=" + this.color + ", name=" + this.name + ", indicator=" + this.indicator + ")";
    }

    public PoiSelection(int i, String str, PointOfImpactIndicator pointOfImpactIndicator) {
        this.color = i;
        this.name = str;
        this.indicator = pointOfImpactIndicator;
    }

    public final int getColor() {
        return this.color;
    }

    public final PointOfImpactIndicator getIndicator() {
        return this.indicator;
    }

    public final String getName() {
        return this.name;
    }
}
