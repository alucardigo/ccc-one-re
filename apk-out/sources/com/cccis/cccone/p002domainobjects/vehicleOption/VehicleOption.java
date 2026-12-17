package com.cccis.cccone.p002domainobjects.vehicleOption;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOption.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003Jx\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u00102J\u0014\u00103\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0006HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010$\"\u0004\b'\u0010&¨\u00067"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOption;", "", "code", "", "displayString", "sequence", "", "subSequence", "relatedOptions", "", "exclusiveGroupingIDs", "type", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;", "isSelected", "", "isInstalled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;ZZ)V", "getCode", "()Ljava/lang/String;", "getDisplayString", "getSequence", "()Ljava/lang/Integer;", "setSequence", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSubSequence", "setSubSequence", "getRelatedOptions", "()Ljava/util/List;", "setRelatedOptions", "(Ljava/util/List;)V", "getExclusiveGroupingIDs", "setExclusiveGroupingIDs", "getType", "()Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;", "()Z", "setSelected", "(Z)V", "setInstalled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;ZZ)Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOption;", "equals", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOption {
    private final String code;
    private final String displayString;
    private List<String> exclusiveGroupingIDs;
    private transient boolean isInstalled;
    private transient boolean isSelected;
    private List<String> relatedOptions;
    private Integer sequence;
    private Integer subSequence;
    private final VehicleOptionType type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleOption copy$default(VehicleOption vehicleOption, String str, String str2, Integer num, Integer num2, List list, List list2, VehicleOptionType vehicleOptionType, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleOption.code;
        }
        if ((i & 2) != 0) {
            str2 = vehicleOption.displayString;
        }
        if ((i & 4) != 0) {
            num = vehicleOption.sequence;
        }
        if ((i & 8) != 0) {
            num2 = vehicleOption.subSequence;
        }
        if ((i & 16) != 0) {
            list = vehicleOption.relatedOptions;
        }
        if ((i & 32) != 0) {
            list2 = vehicleOption.exclusiveGroupingIDs;
        }
        if ((i & 64) != 0) {
            vehicleOptionType = vehicleOption.type;
        }
        if ((i & 128) != 0) {
            z = vehicleOption.isSelected;
        }
        if ((i & 256) != 0) {
            z2 = vehicleOption.isInstalled;
        }
        boolean z3 = z;
        boolean z4 = z2;
        List list3 = list2;
        VehicleOptionType vehicleOptionType2 = vehicleOptionType;
        List list4 = list;
        Integer num3 = num;
        return vehicleOption.copy(str, str2, num3, num2, list4, list3, vehicleOptionType2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayString() {
        return this.displayString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSubSequence() {
        return this.subSequence;
    }

    public final List<String> component5() {
        return this.relatedOptions;
    }

    public final List<String> component6() {
        return this.exclusiveGroupingIDs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VehicleOptionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    public final VehicleOption copy(String code, String displayString, Integer sequence, Integer subSequence, List<String> relatedOptions, List<String> exclusiveGroupingIDs, VehicleOptionType type, boolean isSelected, boolean isInstalled) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayString, "displayString");
        Intrinsics.checkNotNullParameter(relatedOptions, "relatedOptions");
        Intrinsics.checkNotNullParameter(exclusiveGroupingIDs, "exclusiveGroupingIDs");
        Intrinsics.checkNotNullParameter(type, "type");
        return new VehicleOption(code, displayString, sequence, subSequence, relatedOptions, exclusiveGroupingIDs, type, isSelected, isInstalled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOption)) {
            return false;
        }
        VehicleOption vehicleOption = (VehicleOption) other;
        return Intrinsics.areEqual(this.code, vehicleOption.code) && Intrinsics.areEqual(this.displayString, vehicleOption.displayString) && Intrinsics.areEqual(this.sequence, vehicleOption.sequence) && Intrinsics.areEqual(this.subSequence, vehicleOption.subSequence) && Intrinsics.areEqual(this.relatedOptions, vehicleOption.relatedOptions) && Intrinsics.areEqual(this.exclusiveGroupingIDs, vehicleOption.exclusiveGroupingIDs) && this.type == vehicleOption.type && this.isSelected == vehicleOption.isSelected && this.isInstalled == vehicleOption.isInstalled;
    }

    public int hashCode() {
        int iHashCode = ((this.code.hashCode() * 31) + this.displayString.hashCode()) * 31;
        Integer num = this.sequence;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.subSequence;
        return ((((((((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.relatedOptions.hashCode()) * 31) + this.exclusiveGroupingIDs.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isInstalled);
    }

    public String toString() {
        return "VehicleOption(code=" + this.code + ", displayString=" + this.displayString + ", sequence=" + this.sequence + ", subSequence=" + this.subSequence + ", relatedOptions=" + this.relatedOptions + ", exclusiveGroupingIDs=" + this.exclusiveGroupingIDs + ", type=" + this.type + ", isSelected=" + this.isSelected + ", isInstalled=" + this.isInstalled + ")";
    }

    public VehicleOption(String code, String displayString, Integer num, Integer num2, List<String> relatedOptions, List<String> exclusiveGroupingIDs, VehicleOptionType type, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayString, "displayString");
        Intrinsics.checkNotNullParameter(relatedOptions, "relatedOptions");
        Intrinsics.checkNotNullParameter(exclusiveGroupingIDs, "exclusiveGroupingIDs");
        Intrinsics.checkNotNullParameter(type, "type");
        this.code = code;
        this.displayString = displayString;
        this.sequence = num;
        this.subSequence = num2;
        this.relatedOptions = relatedOptions;
        this.exclusiveGroupingIDs = exclusiveGroupingIDs;
        this.type = type;
        this.isSelected = z;
        this.isInstalled = z2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDisplayString() {
        return this.displayString;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final void setSequence(Integer num) {
        this.sequence = num;
    }

    public final Integer getSubSequence() {
        return this.subSequence;
    }

    public final void setSubSequence(Integer num) {
        this.subSequence = num;
    }

    public /* synthetic */ VehicleOption(String str, String str2, Integer num, Integer num2, List list, List list2, VehicleOptionType vehicleOptionType, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? VehicleOptionType.Unknown : vehicleOptionType, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2);
    }

    public final List<String> getRelatedOptions() {
        return this.relatedOptions;
    }

    public final void setRelatedOptions(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.relatedOptions = list;
    }

    public final List<String> getExclusiveGroupingIDs() {
        return this.exclusiveGroupingIDs;
    }

    public final void setExclusiveGroupingIDs(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.exclusiveGroupingIDs = list;
    }

    public final VehicleOptionType getType() {
        return this.type;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    public final void setInstalled(boolean z) {
        this.isInstalled = z;
    }
}
