package com.cccis.cccone.views.workFile.areas.vehicle.claimOffice;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClaimOfficePoiLabels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/PoiEntry;", "", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "label", "", "<init>", "(Lcom/cccis/cccone/domainobjects/PointOfImpact;Ljava/lang/String;)V", "getPoi", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiEntry {
    public static final int $stable = 0;
    private final String label;
    private final PointOfImpact poi;

    public static /* synthetic */ PoiEntry copy$default(PoiEntry poiEntry, PointOfImpact pointOfImpact, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            pointOfImpact = poiEntry.poi;
        }
        if ((i & 2) != 0) {
            str = poiEntry.label;
        }
        return poiEntry.copy(pointOfImpact, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointOfImpact getPoi() {
        return this.poi;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final PoiEntry copy(PointOfImpact poi, String label) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        Intrinsics.checkNotNullParameter(label, "label");
        return new PoiEntry(poi, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiEntry)) {
            return false;
        }
        PoiEntry poiEntry = (PoiEntry) other;
        return this.poi == poiEntry.poi && Intrinsics.areEqual(this.label, poiEntry.label);
    }

    public int hashCode() {
        return (this.poi.hashCode() * 31) + this.label.hashCode();
    }

    public String toString() {
        return "PoiEntry(poi=" + this.poi + ", label=" + this.label + ")";
    }

    public PoiEntry(PointOfImpact poi, String label) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        Intrinsics.checkNotNullParameter(label, "label");
        this.poi = poi;
        this.label = label;
    }

    public final String getLabel() {
        return this.label;
    }

    public final PointOfImpact getPoi() {
        return this.poi;
    }
}
