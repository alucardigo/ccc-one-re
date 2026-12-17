package com.cccis.cccone.views.workFile.areas.vehicle.claimOffice;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ClaimOfficePoiLabels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\n\u0010\u0015\u001a\u00020\rH\u0096\u0080\u0004R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "", "carrierEntries", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/PoiEntry;", "<init>", "(Ljava/util/List;)V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "getEntries", "()Ljava/util/List;", "labels", "", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "", "labelFor", "poi", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClaimOfficePoiLabels {
    public static final int $stable = 8;
    private final List<PoiEntry> entries;
    private final Map<PointOfImpact, String> labels;

    public ClaimOfficePoiLabels(List<PoiEntry> carrierEntries) {
        Intrinsics.checkNotNullParameter(carrierEntries, "carrierEntries");
        ArrayList arrayList = new ArrayList();
        for (Object obj : carrierEntries) {
            if (((PoiEntry) obj).getPoi() != PointOfImpact.POI0) {
                arrayList.add(obj);
            }
        }
        PointOfImpact pointOfImpact = PointOfImpact.POI0;
        String string = PointOfImpact.POI0.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<PoiEntry> listPlus = CollectionsKt.plus((Collection<? extends PoiEntry>) arrayList, new PoiEntry(pointOfImpact, string));
        this.entries = listPlus;
        List<PoiEntry> list = listPlus;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (PoiEntry poiEntry : list) {
            Pair pair = TuplesKt.to(poiEntry.getPoi(), poiEntry.getLabel());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.labels = linkedHashMap;
    }

    public final List<PoiEntry> getEntries() {
        return this.entries;
    }

    public final String labelFor(PointOfImpact poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        return this.labels.get(poi);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof ClaimOfficePoiLabels) && Intrinsics.areEqual(this.entries, ((ClaimOfficePoiLabels) other).entries);
        }
        return true;
    }

    public int hashCode() {
        return this.entries.hashCode();
    }

    public String toString() {
        return "ClaimOfficePoiLabels(entries=" + this.entries + ")";
    }
}
