package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabels;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.PoiEntry;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehiclePointOfImpactViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0002J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÂ\u0003JA\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DropdownState;", "", "selectedPoi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "ordinal", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", Constants.ENABLE_DISABLE, "", "excludedPoi", "poiLabels", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "<init>", "(Lcom/cccis/cccone/domainobjects/PointOfImpact;Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;ZLcom/cccis/cccone/domainobjects/PointOfImpact;Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;)V", "getSelectedPoi", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getOrdinal", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "()Z", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/PoiEntry;", "getEntries", "()Ljava/util/List;", "selectedEntryIndex", "", "getSelectedEntryIndex", "()I", "entriesExcluding", "poi", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DropdownState {
    public static final int $stable = 8;
    private final List<PoiEntry> entries;
    private final PointOfImpact excludedPoi;
    private final boolean isEnabled;
    private final PointOfImpactOrdinal ordinal;
    private final ClaimOfficePoiLabels poiLabels;
    private final int selectedEntryIndex;
    private final PointOfImpact selectedPoi;

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final PointOfImpact getExcludedPoi() {
        return this.excludedPoi;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final ClaimOfficePoiLabels getPoiLabels() {
        return this.poiLabels;
    }

    public static /* synthetic */ DropdownState copy$default(DropdownState dropdownState, PointOfImpact pointOfImpact, PointOfImpactOrdinal pointOfImpactOrdinal, boolean z, PointOfImpact pointOfImpact2, ClaimOfficePoiLabels claimOfficePoiLabels, int i, Object obj) {
        if ((i & 1) != 0) {
            pointOfImpact = dropdownState.selectedPoi;
        }
        if ((i & 2) != 0) {
            pointOfImpactOrdinal = dropdownState.ordinal;
        }
        if ((i & 4) != 0) {
            z = dropdownState.isEnabled;
        }
        if ((i & 8) != 0) {
            pointOfImpact2 = dropdownState.excludedPoi;
        }
        if ((i & 16) != 0) {
            claimOfficePoiLabels = dropdownState.poiLabels;
        }
        ClaimOfficePoiLabels claimOfficePoiLabels2 = claimOfficePoiLabels;
        boolean z2 = z;
        return dropdownState.copy(pointOfImpact, pointOfImpactOrdinal, z2, pointOfImpact2, claimOfficePoiLabels2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointOfImpact getSelectedPoi() {
        return this.selectedPoi;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PointOfImpactOrdinal getOrdinal() {
        return this.ordinal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final DropdownState copy(PointOfImpact selectedPoi, PointOfImpactOrdinal ordinal, boolean isEnabled, PointOfImpact excludedPoi, ClaimOfficePoiLabels poiLabels) {
        Intrinsics.checkNotNullParameter(ordinal, "ordinal");
        return new DropdownState(selectedPoi, ordinal, isEnabled, excludedPoi, poiLabels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropdownState)) {
            return false;
        }
        DropdownState dropdownState = (DropdownState) other;
        return this.selectedPoi == dropdownState.selectedPoi && this.ordinal == dropdownState.ordinal && this.isEnabled == dropdownState.isEnabled && this.excludedPoi == dropdownState.excludedPoi && Intrinsics.areEqual(this.poiLabels, dropdownState.poiLabels);
    }

    public int hashCode() {
        PointOfImpact pointOfImpact = this.selectedPoi;
        int iHashCode = (((((pointOfImpact == null ? 0 : pointOfImpact.hashCode()) * 31) + this.ordinal.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        PointOfImpact pointOfImpact2 = this.excludedPoi;
        int iHashCode2 = (iHashCode + (pointOfImpact2 == null ? 0 : pointOfImpact2.hashCode())) * 31;
        ClaimOfficePoiLabels claimOfficePoiLabels = this.poiLabels;
        return iHashCode2 + (claimOfficePoiLabels != null ? claimOfficePoiLabels.hashCode() : 0);
    }

    public String toString() {
        return "DropdownState(selectedPoi=" + this.selectedPoi + ", ordinal=" + this.ordinal + ", isEnabled=" + this.isEnabled + ", excludedPoi=" + this.excludedPoi + ", poiLabels=" + this.poiLabels + ")";
    }

    public DropdownState(PointOfImpact pointOfImpact, PointOfImpactOrdinal ordinal, boolean z, PointOfImpact pointOfImpact2, ClaimOfficePoiLabels claimOfficePoiLabels) {
        Intrinsics.checkNotNullParameter(ordinal, "ordinal");
        this.selectedPoi = pointOfImpact;
        this.ordinal = ordinal;
        this.isEnabled = z;
        this.excludedPoi = pointOfImpact2;
        this.poiLabels = claimOfficePoiLabels;
        List<PoiEntry> listEntriesExcluding = entriesExcluding(pointOfImpact2);
        this.entries = listEntriesExcluding;
        Iterator<PoiEntry> it = listEntriesExcluding.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getPoi() == this.selectedPoi) {
                this.selectedEntryIndex = i;
            }
            i++;
        }
        i = -1;
        this.selectedEntryIndex = i;
    }

    public /* synthetic */ DropdownState(PointOfImpact pointOfImpact, PointOfImpactOrdinal pointOfImpactOrdinal, boolean z, PointOfImpact pointOfImpact2, ClaimOfficePoiLabels claimOfficePoiLabels, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pointOfImpact, pointOfImpactOrdinal, z, (i & 8) != 0 ? null : pointOfImpact2, (i & 16) != 0 ? null : claimOfficePoiLabels);
    }

    public final PointOfImpact getSelectedPoi() {
        return this.selectedPoi;
    }

    public final PointOfImpactOrdinal getOrdinal() {
        return this.ordinal;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final List<PoiEntry> getEntries() {
        return this.entries;
    }

    public final int getSelectedEntryIndex() {
        return this.selectedEntryIndex;
    }

    private final List<PoiEntry> entriesExcluding(PointOfImpact poi) {
        List<PoiEntry> entries;
        ClaimOfficePoiLabels claimOfficePoiLabels = this.poiLabels;
        if (claimOfficePoiLabels == null || (entries = claimOfficePoiLabels.getEntries()) == null) {
            entries = VehiclePointOfImpactViewModelKt.stockPoiEntries;
        }
        if (poi == null || poi == PointOfImpact.POI0) {
            return entries;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((PoiEntry) obj).getPoi() != poi) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
