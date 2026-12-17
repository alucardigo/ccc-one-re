package com.cccis.cccone.views.workFile.areas.vehicle.claimOffice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClaimOfficeImpactPointRow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRow;", "", "carrierCode", "", "ciecaCode", "", "descriptionText", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getCarrierCode", "()Ljava/lang/String;", "getCiecaCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDescriptionText", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRow;", "equals", "", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClaimOfficeImpactPointRow {
    public static final int $stable = 0;
    private final String carrierCode;
    private final Integer ciecaCode;
    private final String descriptionText;

    public ClaimOfficeImpactPointRow() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ClaimOfficeImpactPointRow copy$default(ClaimOfficeImpactPointRow claimOfficeImpactPointRow, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = claimOfficeImpactPointRow.carrierCode;
        }
        if ((i & 2) != 0) {
            num = claimOfficeImpactPointRow.ciecaCode;
        }
        if ((i & 4) != 0) {
            str2 = claimOfficeImpactPointRow.descriptionText;
        }
        return claimOfficeImpactPointRow.copy(str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarrierCode() {
        return this.carrierCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCiecaCode() {
        return this.ciecaCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final ClaimOfficeImpactPointRow copy(String carrierCode, Integer ciecaCode, String descriptionText) {
        return new ClaimOfficeImpactPointRow(carrierCode, ciecaCode, descriptionText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClaimOfficeImpactPointRow)) {
            return false;
        }
        ClaimOfficeImpactPointRow claimOfficeImpactPointRow = (ClaimOfficeImpactPointRow) other;
        return Intrinsics.areEqual(this.carrierCode, claimOfficeImpactPointRow.carrierCode) && Intrinsics.areEqual(this.ciecaCode, claimOfficeImpactPointRow.ciecaCode) && Intrinsics.areEqual(this.descriptionText, claimOfficeImpactPointRow.descriptionText);
    }

    public int hashCode() {
        String str = this.carrierCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.ciecaCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.descriptionText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ClaimOfficeImpactPointRow(carrierCode=" + this.carrierCode + ", ciecaCode=" + this.ciecaCode + ", descriptionText=" + this.descriptionText + ")";
    }

    public ClaimOfficeImpactPointRow(String str, Integer num, String str2) {
        this.carrierCode = str;
        this.ciecaCode = num;
        this.descriptionText = str2;
    }

    public /* synthetic */ ClaimOfficeImpactPointRow(String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2);
    }

    public final String getCarrierCode() {
        return this.carrierCode;
    }

    public final Integer getCiecaCode() {
        return this.ciecaCode;
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }
}
