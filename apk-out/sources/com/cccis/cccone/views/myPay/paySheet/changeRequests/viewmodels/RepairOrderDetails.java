package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeMissingROVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/RepairOrderDetails;", "", "roNumber", "", "roId", "", "vehicleDescription", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getRoNumber", "()Ljava/lang/String;", "getRoId", "()J", "getVehicleDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RepairOrderDetails {
    public static final int $stable = 0;
    private final long roId;
    private final String roNumber;
    private final String vehicleDescription;

    public static /* synthetic */ RepairOrderDetails copy$default(RepairOrderDetails repairOrderDetails, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = repairOrderDetails.roNumber;
        }
        if ((i & 2) != 0) {
            j = repairOrderDetails.roId;
        }
        if ((i & 4) != 0) {
            str2 = repairOrderDetails.vehicleDescription;
        }
        return repairOrderDetails.copy(str, j, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoNumber() {
        return this.roNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRoId() {
        return this.roId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final RepairOrderDetails copy(String roNumber, long roId, String vehicleDescription) {
        return new RepairOrderDetails(roNumber, roId, vehicleDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairOrderDetails)) {
            return false;
        }
        RepairOrderDetails repairOrderDetails = (RepairOrderDetails) other;
        return Intrinsics.areEqual(this.roNumber, repairOrderDetails.roNumber) && this.roId == repairOrderDetails.roId && Intrinsics.areEqual(this.vehicleDescription, repairOrderDetails.vehicleDescription);
    }

    public int hashCode() {
        String str = this.roNumber;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.roId)) * 31;
        String str2 = this.vehicleDescription;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RepairOrderDetails(roNumber=" + this.roNumber + ", roId=" + this.roId + ", vehicleDescription=" + this.vehicleDescription + ")";
    }

    public RepairOrderDetails(String str, long j, String str2) {
        this.roNumber = str;
        this.roId = j;
        this.vehicleDescription = str2;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final long getRoId() {
        return this.roId;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }
}
