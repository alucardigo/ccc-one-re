package com.cccis.cccone.p002domainobjects.vehicleOption;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOption.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionPackage;", "", "name", "", "optionCodes", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getOptionCodes", "()Ljava/util/List;", "setOptionCodes", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOptionPackage {
    private final String name;
    private List<String> optionCodes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleOptionPackage copy$default(VehicleOptionPackage vehicleOptionPackage, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleOptionPackage.name;
        }
        if ((i & 2) != 0) {
            list = vehicleOptionPackage.optionCodes;
        }
        return vehicleOptionPackage.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component2() {
        return this.optionCodes;
    }

    public final VehicleOptionPackage copy(String name, List<String> optionCodes) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new VehicleOptionPackage(name, optionCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOptionPackage)) {
            return false;
        }
        VehicleOptionPackage vehicleOptionPackage = (VehicleOptionPackage) other;
        return Intrinsics.areEqual(this.name, vehicleOptionPackage.name) && Intrinsics.areEqual(this.optionCodes, vehicleOptionPackage.optionCodes);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        List<String> list = this.optionCodes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "VehicleOptionPackage(name=" + this.name + ", optionCodes=" + this.optionCodes + ")";
    }

    public VehicleOptionPackage(String name, List<String> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.optionCodes = list;
    }

    public /* synthetic */ VehicleOptionPackage(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list);
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getOptionCodes() {
        return this.optionCodes;
    }

    public final void setOptionCodes(List<String> list) {
        this.optionCodes = list;
    }
}
