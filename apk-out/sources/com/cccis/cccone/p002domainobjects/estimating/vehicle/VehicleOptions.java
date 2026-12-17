package com.cccis.cccone.p002domainobjects.estimating.vehicle;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOptions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003Ji\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006!"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "", "standardVehicleId", "", "optionSetCode", "selectedOptions", "", "selectedPackages", "installedOptions", "installedPackages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getStandardVehicleId", "()Ljava/lang/String;", "getOptionSetCode", "getSelectedOptions", "()Ljava/util/List;", "getSelectedPackages", "getInstalledOptions", "getInstalledPackages", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOptions {
    private final List<String> installedOptions;
    private final List<String> installedPackages;
    private final String optionSetCode;
    private final List<String> selectedOptions;
    private final List<String> selectedPackages;
    private final String standardVehicleId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleOptions copy$default(VehicleOptions vehicleOptions, String str, String str2, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleOptions.standardVehicleId;
        }
        if ((i & 2) != 0) {
            str2 = vehicleOptions.optionSetCode;
        }
        if ((i & 4) != 0) {
            list = vehicleOptions.selectedOptions;
        }
        if ((i & 8) != 0) {
            list2 = vehicleOptions.selectedPackages;
        }
        if ((i & 16) != 0) {
            list3 = vehicleOptions.installedOptions;
        }
        if ((i & 32) != 0) {
            list4 = vehicleOptions.installedPackages;
        }
        List list5 = list3;
        List list6 = list4;
        return vehicleOptions.copy(str, str2, list, list2, list5, list6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStandardVehicleId() {
        return this.standardVehicleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOptionSetCode() {
        return this.optionSetCode;
    }

    public final List<String> component3() {
        return this.selectedOptions;
    }

    public final List<String> component4() {
        return this.selectedPackages;
    }

    public final List<String> component5() {
        return this.installedOptions;
    }

    public final List<String> component6() {
        return this.installedPackages;
    }

    public final VehicleOptions copy(String standardVehicleId, String optionSetCode, List<String> selectedOptions, List<String> selectedPackages, List<String> installedOptions, List<String> installedPackages) {
        return new VehicleOptions(standardVehicleId, optionSetCode, selectedOptions, selectedPackages, installedOptions, installedPackages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOptions)) {
            return false;
        }
        VehicleOptions vehicleOptions = (VehicleOptions) other;
        return Intrinsics.areEqual(this.standardVehicleId, vehicleOptions.standardVehicleId) && Intrinsics.areEqual(this.optionSetCode, vehicleOptions.optionSetCode) && Intrinsics.areEqual(this.selectedOptions, vehicleOptions.selectedOptions) && Intrinsics.areEqual(this.selectedPackages, vehicleOptions.selectedPackages) && Intrinsics.areEqual(this.installedOptions, vehicleOptions.installedOptions) && Intrinsics.areEqual(this.installedPackages, vehicleOptions.installedPackages);
    }

    public int hashCode() {
        String str = this.standardVehicleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.optionSetCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.selectedOptions;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.selectedPackages;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.installedOptions;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.installedPackages;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "VehicleOptions(standardVehicleId=" + this.standardVehicleId + ", optionSetCode=" + this.optionSetCode + ", selectedOptions=" + this.selectedOptions + ", selectedPackages=" + this.selectedPackages + ", installedOptions=" + this.installedOptions + ", installedPackages=" + this.installedPackages + ")";
    }

    public VehicleOptions(String str, String str2, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.standardVehicleId = str;
        this.optionSetCode = str2;
        this.selectedOptions = list;
        this.selectedPackages = list2;
        this.installedOptions = list3;
        this.installedPackages = list4;
    }

    public final String getStandardVehicleId() {
        return this.standardVehicleId;
    }

    public final String getOptionSetCode() {
        return this.optionSetCode;
    }

    public final List<String> getSelectedOptions() {
        return this.selectedOptions;
    }

    public final List<String> getSelectedPackages() {
        return this.selectedPackages;
    }

    public final List<String> getInstalledOptions() {
        return this.installedOptions;
    }

    public final List<String> getInstalledPackages() {
        return this.installedPackages;
    }
}
