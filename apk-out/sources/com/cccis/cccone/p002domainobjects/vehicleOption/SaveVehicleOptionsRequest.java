package com.cccis.cccone.p002domainobjects.vehicleOption;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaveVehicleOptionsRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicleOption/SaveVehicleOptionsRequest;", "", "selectedOptions", "", "", "selectedPackages", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getSelectedOptions", "()Ljava/util/List;", "getSelectedPackages", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SaveVehicleOptionsRequest {
    private final List<String> selectedOptions;
    private final List<String> selectedPackages;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SaveVehicleOptionsRequest copy$default(SaveVehicleOptionsRequest saveVehicleOptionsRequest, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = saveVehicleOptionsRequest.selectedOptions;
        }
        if ((i & 2) != 0) {
            list2 = saveVehicleOptionsRequest.selectedPackages;
        }
        return saveVehicleOptionsRequest.copy(list, list2);
    }

    public final List<String> component1() {
        return this.selectedOptions;
    }

    public final List<String> component2() {
        return this.selectedPackages;
    }

    public final SaveVehicleOptionsRequest copy(List<String> selectedOptions, List<String> selectedPackages) {
        return new SaveVehicleOptionsRequest(selectedOptions, selectedPackages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveVehicleOptionsRequest)) {
            return false;
        }
        SaveVehicleOptionsRequest saveVehicleOptionsRequest = (SaveVehicleOptionsRequest) other;
        return Intrinsics.areEqual(this.selectedOptions, saveVehicleOptionsRequest.selectedOptions) && Intrinsics.areEqual(this.selectedPackages, saveVehicleOptionsRequest.selectedPackages);
    }

    public int hashCode() {
        List<String> list = this.selectedOptions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.selectedPackages;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "SaveVehicleOptionsRequest(selectedOptions=" + this.selectedOptions + ", selectedPackages=" + this.selectedPackages + ")";
    }

    public SaveVehicleOptionsRequest(List<String> list, List<String> list2) {
        this.selectedOptions = list;
        this.selectedPackages = list2;
    }

    public final List<String> getSelectedOptions() {
        return this.selectedOptions;
    }

    public final List<String> getSelectedPackages() {
        return this.selectedPackages;
    }
}
