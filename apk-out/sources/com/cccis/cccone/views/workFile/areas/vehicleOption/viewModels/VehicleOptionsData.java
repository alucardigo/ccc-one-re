package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileVehicleOptionsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsData;", "", "optionGroups", "", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionGroup;", "installedOptions", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOptionGroups", "()Ljava/util/List;", "setOptionGroups", "(Ljava/util/List;)V", "getInstalledOptions", "setInstalledOptions", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOptionsData {
    public static final int $stable = 8;
    private List<String> installedOptions;
    private List<VehicleOptionGroup> optionGroups;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleOptionsData copy$default(VehicleOptionsData vehicleOptionsData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = vehicleOptionsData.optionGroups;
        }
        if ((i & 2) != 0) {
            list2 = vehicleOptionsData.installedOptions;
        }
        return vehicleOptionsData.copy(list, list2);
    }

    public final List<VehicleOptionGroup> component1() {
        return this.optionGroups;
    }

    public final List<String> component2() {
        return this.installedOptions;
    }

    public final VehicleOptionsData copy(List<VehicleOptionGroup> optionGroups, List<String> installedOptions) {
        Intrinsics.checkNotNullParameter(optionGroups, "optionGroups");
        return new VehicleOptionsData(optionGroups, installedOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOptionsData)) {
            return false;
        }
        VehicleOptionsData vehicleOptionsData = (VehicleOptionsData) other;
        return Intrinsics.areEqual(this.optionGroups, vehicleOptionsData.optionGroups) && Intrinsics.areEqual(this.installedOptions, vehicleOptionsData.installedOptions);
    }

    public int hashCode() {
        int iHashCode = this.optionGroups.hashCode() * 31;
        List<String> list = this.installedOptions;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "VehicleOptionsData(optionGroups=" + this.optionGroups + ", installedOptions=" + this.installedOptions + ")";
    }

    public VehicleOptionsData(List<VehicleOptionGroup> optionGroups, List<String> list) {
        Intrinsics.checkNotNullParameter(optionGroups, "optionGroups");
        this.optionGroups = optionGroups;
        this.installedOptions = list;
    }

    public final List<VehicleOptionGroup> getOptionGroups() {
        return this.optionGroups;
    }

    public final void setOptionGroups(List<VehicleOptionGroup> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.optionGroups = list;
    }

    public final List<String> getInstalledOptions() {
        return this.installedOptions;
    }

    public final void setInstalledOptions(List<String> list) {
        this.installedOptions = list;
    }
}
