package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.workfilecommon.claim.domainObject.ClaimInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TLValuationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequest;", "", "workfileId", "", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;", "requestNumber", "", "valuationDateTime", "Lkotlinx/datetime/LocalDateTime;", "vehicleOwnerFirstName", "vehicleOwnerLastName", "claimInfo", "Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/domainObject/ClaimInfo;", "<init>", "(JLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/domainObject/ClaimInfo;)V", "getWorkfileId", "()J", "getStatus", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;", "getRequestNumber", "()Ljava/lang/String;", "getValuationDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getVehicleOwnerFirstName", "getVehicleOwnerLastName", "getClaimInfo", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/domainObject/ClaimInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TLValuationRequest {
    private final ClaimInfo claimInfo;
    private final String requestNumber;
    private final TLValuationRequestStatus status;
    private final LocalDateTime valuationDateTime;
    private final String vehicleOwnerFirstName;
    private final String vehicleOwnerLastName;
    private final long workfileId;

    public static /* synthetic */ TLValuationRequest copy$default(TLValuationRequest tLValuationRequest, long j, TLValuationRequestStatus tLValuationRequestStatus, String str, LocalDateTime localDateTime, String str2, String str3, ClaimInfo claimInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            j = tLValuationRequest.workfileId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            tLValuationRequestStatus = tLValuationRequest.status;
        }
        TLValuationRequestStatus tLValuationRequestStatus2 = tLValuationRequestStatus;
        if ((i & 4) != 0) {
            str = tLValuationRequest.requestNumber;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            localDateTime = tLValuationRequest.valuationDateTime;
        }
        LocalDateTime localDateTime2 = localDateTime;
        if ((i & 16) != 0) {
            str2 = tLValuationRequest.vehicleOwnerFirstName;
        }
        return tLValuationRequest.copy(j2, tLValuationRequestStatus2, str4, localDateTime2, str2, (i & 32) != 0 ? tLValuationRequest.vehicleOwnerLastName : str3, (i & 64) != 0 ? tLValuationRequest.claimInfo : claimInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TLValuationRequestStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestNumber() {
        return this.requestNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getValuationDateTime() {
        return this.valuationDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVehicleOwnerFirstName() {
        return this.vehicleOwnerFirstName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVehicleOwnerLastName() {
        return this.vehicleOwnerLastName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ClaimInfo getClaimInfo() {
        return this.claimInfo;
    }

    public final TLValuationRequest copy(long workfileId, TLValuationRequestStatus status, String requestNumber, LocalDateTime valuationDateTime, String vehicleOwnerFirstName, String vehicleOwnerLastName, ClaimInfo claimInfo) {
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        return new TLValuationRequest(workfileId, status, requestNumber, valuationDateTime, vehicleOwnerFirstName, vehicleOwnerLastName, claimInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationRequest)) {
            return false;
        }
        TLValuationRequest tLValuationRequest = (TLValuationRequest) other;
        return this.workfileId == tLValuationRequest.workfileId && this.status == tLValuationRequest.status && Intrinsics.areEqual(this.requestNumber, tLValuationRequest.requestNumber) && Intrinsics.areEqual(this.valuationDateTime, tLValuationRequest.valuationDateTime) && Intrinsics.areEqual(this.vehicleOwnerFirstName, tLValuationRequest.vehicleOwnerFirstName) && Intrinsics.areEqual(this.vehicleOwnerLastName, tLValuationRequest.vehicleOwnerLastName) && Intrinsics.areEqual(this.claimInfo, tLValuationRequest.claimInfo);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.workfileId) * 31;
        TLValuationRequestStatus tLValuationRequestStatus = this.status;
        int iHashCode2 = (iHashCode + (tLValuationRequestStatus == null ? 0 : tLValuationRequestStatus.hashCode())) * 31;
        String str = this.requestNumber;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        LocalDateTime localDateTime = this.valuationDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str2 = this.vehicleOwnerFirstName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicleOwnerLastName;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.claimInfo.hashCode();
    }

    public String toString() {
        return "TLValuationRequest(workfileId=" + this.workfileId + ", status=" + this.status + ", requestNumber=" + this.requestNumber + ", valuationDateTime=" + this.valuationDateTime + ", vehicleOwnerFirstName=" + this.vehicleOwnerFirstName + ", vehicleOwnerLastName=" + this.vehicleOwnerLastName + ", claimInfo=" + this.claimInfo + ")";
    }

    public TLValuationRequest(long j, TLValuationRequestStatus tLValuationRequestStatus, String str, LocalDateTime localDateTime, String str2, String str3, ClaimInfo claimInfo) {
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        this.workfileId = j;
        this.status = tLValuationRequestStatus;
        this.requestNumber = str;
        this.valuationDateTime = localDateTime;
        this.vehicleOwnerFirstName = str2;
        this.vehicleOwnerLastName = str3;
        this.claimInfo = claimInfo;
    }

    public /* synthetic */ TLValuationRequest(long j, TLValuationRequestStatus tLValuationRequestStatus, String str, LocalDateTime localDateTime, String str2, String str3, ClaimInfo claimInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : tLValuationRequestStatus, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : localDateTime, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, claimInfo);
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final TLValuationRequestStatus getStatus() {
        return this.status;
    }

    public final String getRequestNumber() {
        return this.requestNumber;
    }

    public final LocalDateTime getValuationDateTime() {
        return this.valuationDateTime;
    }

    public final String getVehicleOwnerFirstName() {
        return this.vehicleOwnerFirstName;
    }

    public final String getVehicleOwnerLastName() {
        return this.vehicleOwnerLastName;
    }

    public final ClaimInfo getClaimInfo() {
        return this.claimInfo;
    }
}
