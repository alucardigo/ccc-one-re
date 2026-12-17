package com.cccis.cccone.rfmobilex.tlvaluation.util;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValuationRequestStatusUpdater.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/util/UpdateStatusIfValuedResult;", "", "vrNumber", "", "updatedVehicleValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "valuationRequestStatus", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;", "reports", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOutputReport;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;Ljava/util/List;)V", "getVrNumber", "()Ljava/lang/String;", "getUpdatedVehicleValuationRequest", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "getValuationRequestStatus", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;", "getReports", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateStatusIfValuedResult {
    private final List<ValuationOutputReport> reports;
    private final VehicleValuationRequest updatedVehicleValuationRequest;
    private final TLValuationRequestStatus valuationRequestStatus;
    private final String vrNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateStatusIfValuedResult copy$default(UpdateStatusIfValuedResult updateStatusIfValuedResult, String str, VehicleValuationRequest vehicleValuationRequest, TLValuationRequestStatus tLValuationRequestStatus, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateStatusIfValuedResult.vrNumber;
        }
        if ((i & 2) != 0) {
            vehicleValuationRequest = updateStatusIfValuedResult.updatedVehicleValuationRequest;
        }
        if ((i & 4) != 0) {
            tLValuationRequestStatus = updateStatusIfValuedResult.valuationRequestStatus;
        }
        if ((i & 8) != 0) {
            list = updateStatusIfValuedResult.reports;
        }
        return updateStatusIfValuedResult.copy(str, vehicleValuationRequest, tLValuationRequestStatus, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVrNumber() {
        return this.vrNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleValuationRequest getUpdatedVehicleValuationRequest() {
        return this.updatedVehicleValuationRequest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TLValuationRequestStatus getValuationRequestStatus() {
        return this.valuationRequestStatus;
    }

    public final List<ValuationOutputReport> component4() {
        return this.reports;
    }

    public final UpdateStatusIfValuedResult copy(String vrNumber, VehicleValuationRequest updatedVehicleValuationRequest, TLValuationRequestStatus valuationRequestStatus, List<ValuationOutputReport> reports) {
        Intrinsics.checkNotNullParameter(updatedVehicleValuationRequest, "updatedVehicleValuationRequest");
        Intrinsics.checkNotNullParameter(valuationRequestStatus, "valuationRequestStatus");
        Intrinsics.checkNotNullParameter(reports, "reports");
        return new UpdateStatusIfValuedResult(vrNumber, updatedVehicleValuationRequest, valuationRequestStatus, reports);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateStatusIfValuedResult)) {
            return false;
        }
        UpdateStatusIfValuedResult updateStatusIfValuedResult = (UpdateStatusIfValuedResult) other;
        return Intrinsics.areEqual(this.vrNumber, updateStatusIfValuedResult.vrNumber) && Intrinsics.areEqual(this.updatedVehicleValuationRequest, updateStatusIfValuedResult.updatedVehicleValuationRequest) && this.valuationRequestStatus == updateStatusIfValuedResult.valuationRequestStatus && Intrinsics.areEqual(this.reports, updateStatusIfValuedResult.reports);
    }

    public int hashCode() {
        String str = this.vrNumber;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.updatedVehicleValuationRequest.hashCode()) * 31) + this.valuationRequestStatus.hashCode()) * 31) + this.reports.hashCode();
    }

    public String toString() {
        return "UpdateStatusIfValuedResult(vrNumber=" + this.vrNumber + ", updatedVehicleValuationRequest=" + this.updatedVehicleValuationRequest + ", valuationRequestStatus=" + this.valuationRequestStatus + ", reports=" + this.reports + ")";
    }

    public UpdateStatusIfValuedResult(String str, VehicleValuationRequest updatedVehicleValuationRequest, TLValuationRequestStatus valuationRequestStatus, List<ValuationOutputReport> reports) {
        Intrinsics.checkNotNullParameter(updatedVehicleValuationRequest, "updatedVehicleValuationRequest");
        Intrinsics.checkNotNullParameter(valuationRequestStatus, "valuationRequestStatus");
        Intrinsics.checkNotNullParameter(reports, "reports");
        this.vrNumber = str;
        this.updatedVehicleValuationRequest = updatedVehicleValuationRequest;
        this.valuationRequestStatus = valuationRequestStatus;
        this.reports = reports;
    }

    public /* synthetic */ UpdateStatusIfValuedResult(String str, VehicleValuationRequest vehicleValuationRequest, TLValuationRequestStatus tLValuationRequestStatus, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, vehicleValuationRequest, tLValuationRequestStatus, list);
    }

    public final String getVrNumber() {
        return this.vrNumber;
    }

    public final VehicleValuationRequest getUpdatedVehicleValuationRequest() {
        return this.updatedVehicleValuationRequest;
    }

    public final TLValuationRequestStatus getValuationRequestStatus() {
        return this.valuationRequestStatus;
    }

    public final List<ValuationOutputReport> getReports() {
        return this.reports;
    }
}
