package com.cccis.cccone.p002domainobjects.vehicleOption;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOption.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016JB\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionGroup;", "", "code", "", "description", "vehicleOptions", "", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOption;", "sequence", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "getCode", "()Ljava/lang/String;", "getDescription", "setDescription", "(Ljava/lang/String;)V", "getVehicleOptions", "()Ljava/util/List;", "setVehicleOptions", "(Ljava/util/List;)V", "getSequence", "()Ljava/lang/Integer;", "setSequence", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionGroup;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOptionGroup {
    private final String code;
    private String description;
    private Integer sequence;
    private List<VehicleOption> vehicleOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleOptionGroup copy$default(VehicleOptionGroup vehicleOptionGroup, String str, String str2, List list, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleOptionGroup.code;
        }
        if ((i & 2) != 0) {
            str2 = vehicleOptionGroup.description;
        }
        if ((i & 4) != 0) {
            list = vehicleOptionGroup.vehicleOptions;
        }
        if ((i & 8) != 0) {
            num = vehicleOptionGroup.sequence;
        }
        return vehicleOptionGroup.copy(str, str2, list, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<VehicleOption> component3() {
        return this.vehicleOptions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    public final VehicleOptionGroup copy(String code, String description, List<VehicleOption> vehicleOptions, Integer sequence) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new VehicleOptionGroup(code, description, vehicleOptions, sequence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOptionGroup)) {
            return false;
        }
        VehicleOptionGroup vehicleOptionGroup = (VehicleOptionGroup) other;
        return Intrinsics.areEqual(this.code, vehicleOptionGroup.code) && Intrinsics.areEqual(this.description, vehicleOptionGroup.description) && Intrinsics.areEqual(this.vehicleOptions, vehicleOptionGroup.vehicleOptions) && Intrinsics.areEqual(this.sequence, vehicleOptionGroup.sequence);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<VehicleOption> list = this.vehicleOptions;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.sequence;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "VehicleOptionGroup(code=" + this.code + ", description=" + this.description + ", vehicleOptions=" + this.vehicleOptions + ", sequence=" + this.sequence + ")";
    }

    public VehicleOptionGroup(String code, String str, List<VehicleOption> list, Integer num) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.description = str;
        this.vehicleOptions = list;
        this.sequence = num;
    }

    public /* synthetic */ VehicleOptionGroup(String str, String str2, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : num);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final List<VehicleOption> getVehicleOptions() {
        return this.vehicleOptions;
    }

    public final void setVehicleOptions(List<VehicleOption> list) {
        this.vehicleOptions = list;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final void setSequence(Integer num) {
        this.sequence = num;
    }
}
