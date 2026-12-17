package com.cccis.cccone.p002domainobjects.repairMethods;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsMakeData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/domainobjects/repairMethods/RepairMethodsMakeData;", "Ljava/io/Serializable;", "makeCode", "", "beginYear", "", "endYear", "isActive", "", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Z)V", "getMakeCode", "()Ljava/lang/String;", "getBeginYear", "()I", "getEndYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;ILjava/lang/Integer;Z)Lcom/cccis/cccone/domainobjects/repairMethods/RepairMethodsMakeData;", "equals", "other", "", "hashCode", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RepairMethodsMakeData implements Serializable {
    private static final long serialVersionUID = -742924068620802720L;
    private final int beginYear;
    private final Integer endYear;
    private final boolean isActive;
    private final String makeCode;

    public static /* synthetic */ RepairMethodsMakeData copy$default(RepairMethodsMakeData repairMethodsMakeData, String str, int i, Integer num, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = repairMethodsMakeData.makeCode;
        }
        if ((i2 & 2) != 0) {
            i = repairMethodsMakeData.beginYear;
        }
        if ((i2 & 4) != 0) {
            num = repairMethodsMakeData.endYear;
        }
        if ((i2 & 8) != 0) {
            z = repairMethodsMakeData.isActive;
        }
        return repairMethodsMakeData.copy(str, i, num, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMakeCode() {
        return this.makeCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBeginYear() {
        return this.beginYear;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getEndYear() {
        return this.endYear;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final RepairMethodsMakeData copy(String makeCode, int beginYear, Integer endYear, boolean isActive) {
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        return new RepairMethodsMakeData(makeCode, beginYear, endYear, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairMethodsMakeData)) {
            return false;
        }
        RepairMethodsMakeData repairMethodsMakeData = (RepairMethodsMakeData) other;
        return Intrinsics.areEqual(this.makeCode, repairMethodsMakeData.makeCode) && this.beginYear == repairMethodsMakeData.beginYear && Intrinsics.areEqual(this.endYear, repairMethodsMakeData.endYear) && this.isActive == repairMethodsMakeData.isActive;
    }

    public int hashCode() {
        int iHashCode = ((this.makeCode.hashCode() * 31) + Integer.hashCode(this.beginYear)) * 31;
        Integer num = this.endYear;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isActive);
    }

    public String toString() {
        return "RepairMethodsMakeData(makeCode=" + this.makeCode + ", beginYear=" + this.beginYear + ", endYear=" + this.endYear + ", isActive=" + this.isActive + ")";
    }

    public RepairMethodsMakeData(String makeCode, int i, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        this.makeCode = makeCode;
        this.beginYear = i;
        this.endYear = num;
        this.isActive = z;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final int getBeginYear() {
        return this.beginYear;
    }

    public final Integer getEndYear() {
        return this.endYear;
    }

    public final boolean isActive() {
        return this.isActive;
    }
}
