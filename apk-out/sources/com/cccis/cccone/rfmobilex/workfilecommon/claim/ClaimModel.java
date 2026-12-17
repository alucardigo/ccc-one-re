package com.cccis.cccone.rfmobilex.workfilecommon.claim;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: ClaimModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/ClaimModel;", "", "claimNumber", "", "totalLossDateTime", "Lkotlinx/datetime/LocalDateTime;", "totalLossType", "<init>", "(Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)V", "getClaimNumber", "()Ljava/lang/String;", "getTotalLossDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getTotalLossType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClaimModel {
    private final String claimNumber;
    private final LocalDateTime totalLossDateTime;
    private final String totalLossType;

    public static /* synthetic */ ClaimModel copy$default(ClaimModel claimModel, String str, LocalDateTime localDateTime, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = claimModel.claimNumber;
        }
        if ((i & 2) != 0) {
            localDateTime = claimModel.totalLossDateTime;
        }
        if ((i & 4) != 0) {
            str2 = claimModel.totalLossType;
        }
        return claimModel.copy(str, localDateTime, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getTotalLossDateTime() {
        return this.totalLossDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalLossType() {
        return this.totalLossType;
    }

    public final ClaimModel copy(String claimNumber, LocalDateTime totalLossDateTime, String totalLossType) {
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        return new ClaimModel(claimNumber, totalLossDateTime, totalLossType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClaimModel)) {
            return false;
        }
        ClaimModel claimModel = (ClaimModel) other;
        return Intrinsics.areEqual(this.claimNumber, claimModel.claimNumber) && Intrinsics.areEqual(this.totalLossDateTime, claimModel.totalLossDateTime) && Intrinsics.areEqual(this.totalLossType, claimModel.totalLossType);
    }

    public int hashCode() {
        int iHashCode = this.claimNumber.hashCode() * 31;
        LocalDateTime localDateTime = this.totalLossDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str = this.totalLossType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ClaimModel(claimNumber=" + this.claimNumber + ", totalLossDateTime=" + this.totalLossDateTime + ", totalLossType=" + this.totalLossType + ")";
    }

    public ClaimModel(String claimNumber, LocalDateTime localDateTime, String str) {
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        this.claimNumber = claimNumber;
        this.totalLossDateTime = localDateTime;
        this.totalLossType = str;
    }

    public /* synthetic */ ClaimModel(String str, LocalDateTime localDateTime, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : localDateTime, (i & 4) != 0 ? null : str2);
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final LocalDateTime getTotalLossDateTime() {
        return this.totalLossDateTime;
    }

    public final String getTotalLossType() {
        return this.totalLossType;
    }
}
