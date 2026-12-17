package com.cccis.cccone.views.workFile.areas.workOrders;

import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.WorkOrderDetails;
import com.cccis.cccone.services.workfile.EstimateError;
import com.cccis.cccone.services.workfile.WorkOrderDetailsError;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrdersViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000fJ\u0006\u0010\u0018\u001a\u00020\u0019J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderDetailsAndEstimateResult;", "", "workOrderDetailsError", "Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;", "estimateError", "Lcom/cccis/cccone/services/workfile/EstimateError;", "workOrderDetails", "Lcom/cccis/cccone/domainobjects/WorkOrderDetails;", "estimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;Lcom/cccis/cccone/services/workfile/EstimateError;Lcom/cccis/cccone/domainobjects/WorkOrderDetails;Lcom/cccis/cccone/domainobjects/Estimate;)V", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;)V", "(Lcom/cccis/cccone/services/workfile/EstimateError;)V", "(Lcom/cccis/cccone/domainobjects/WorkOrderDetails;Lcom/cccis/cccone/domainobjects/Estimate;)V", "getWorkOrderDetailsError", "()Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;", "getEstimateError", "()Lcom/cccis/cccone/services/workfile/EstimateError;", "getWorkOrderDetails", "()Lcom/cccis/cccone/domainobjects/WorkOrderDetails;", "getEstimate", "()Lcom/cccis/cccone/domainobjects/Estimate;", "hasError", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkOrderDetailsAndEstimateResult {
    public static final int $stable = 8;
    private final Estimate estimate;
    private final EstimateError estimateError;
    private final WorkOrderDetails workOrderDetails;
    private final WorkOrderDetailsError workOrderDetailsError;

    public static /* synthetic */ WorkOrderDetailsAndEstimateResult copy$default(WorkOrderDetailsAndEstimateResult workOrderDetailsAndEstimateResult, WorkOrderDetailsError workOrderDetailsError, EstimateError estimateError, WorkOrderDetails workOrderDetails, Estimate estimate, int i, Object obj) {
        if ((i & 1) != 0) {
            workOrderDetailsError = workOrderDetailsAndEstimateResult.workOrderDetailsError;
        }
        if ((i & 2) != 0) {
            estimateError = workOrderDetailsAndEstimateResult.estimateError;
        }
        if ((i & 4) != 0) {
            workOrderDetails = workOrderDetailsAndEstimateResult.workOrderDetails;
        }
        if ((i & 8) != 0) {
            estimate = workOrderDetailsAndEstimateResult.estimate;
        }
        return workOrderDetailsAndEstimateResult.copy(workOrderDetailsError, estimateError, workOrderDetails, estimate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkOrderDetailsError getWorkOrderDetailsError() {
        return this.workOrderDetailsError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EstimateError getEstimateError() {
        return this.estimateError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WorkOrderDetails getWorkOrderDetails() {
        return this.workOrderDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Estimate getEstimate() {
        return this.estimate;
    }

    public final WorkOrderDetailsAndEstimateResult copy(WorkOrderDetailsError workOrderDetailsError, EstimateError estimateError, WorkOrderDetails workOrderDetails, Estimate estimate) {
        return new WorkOrderDetailsAndEstimateResult(workOrderDetailsError, estimateError, workOrderDetails, estimate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOrderDetailsAndEstimateResult)) {
            return false;
        }
        WorkOrderDetailsAndEstimateResult workOrderDetailsAndEstimateResult = (WorkOrderDetailsAndEstimateResult) other;
        return Intrinsics.areEqual(this.workOrderDetailsError, workOrderDetailsAndEstimateResult.workOrderDetailsError) && Intrinsics.areEqual(this.estimateError, workOrderDetailsAndEstimateResult.estimateError) && Intrinsics.areEqual(this.workOrderDetails, workOrderDetailsAndEstimateResult.workOrderDetails) && Intrinsics.areEqual(this.estimate, workOrderDetailsAndEstimateResult.estimate);
    }

    public int hashCode() {
        WorkOrderDetailsError workOrderDetailsError = this.workOrderDetailsError;
        int iHashCode = (workOrderDetailsError == null ? 0 : workOrderDetailsError.hashCode()) * 31;
        EstimateError estimateError = this.estimateError;
        int iHashCode2 = (iHashCode + (estimateError == null ? 0 : estimateError.hashCode())) * 31;
        WorkOrderDetails workOrderDetails = this.workOrderDetails;
        int iHashCode3 = (iHashCode2 + (workOrderDetails == null ? 0 : workOrderDetails.hashCode())) * 31;
        Estimate estimate = this.estimate;
        return iHashCode3 + (estimate != null ? estimate.hashCode() : 0);
    }

    public String toString() {
        return "WorkOrderDetailsAndEstimateResult(workOrderDetailsError=" + this.workOrderDetailsError + ", estimateError=" + this.estimateError + ", workOrderDetails=" + this.workOrderDetails + ", estimate=" + this.estimate + ")";
    }

    private WorkOrderDetailsAndEstimateResult(WorkOrderDetailsError workOrderDetailsError, EstimateError estimateError, WorkOrderDetails workOrderDetails, Estimate estimate) {
        this.workOrderDetailsError = workOrderDetailsError;
        this.estimateError = estimateError;
        this.workOrderDetails = workOrderDetails;
        this.estimate = estimate;
        if ((hasError() || workOrderDetails != null) && (!hasError() || workOrderDetails == null)) {
            return;
        }
        throw new IllegalStateException(("WorkOrderDetailsAndEstimateResult constraint violated. workOrderDetails=" + workOrderDetails + ", estimate=" + estimate + ", workOrderDetailsError=" + workOrderDetailsError + ", estimateError=" + estimateError).toString());
    }

    /* synthetic */ WorkOrderDetailsAndEstimateResult(WorkOrderDetailsError workOrderDetailsError, EstimateError estimateError, WorkOrderDetails workOrderDetails, Estimate estimate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : workOrderDetailsError, (i & 2) != 0 ? null : estimateError, (i & 4) != 0 ? null : workOrderDetails, (i & 8) != 0 ? null : estimate);
    }

    public final WorkOrderDetailsError getWorkOrderDetailsError() {
        return this.workOrderDetailsError;
    }

    public final EstimateError getEstimateError() {
        return this.estimateError;
    }

    public final WorkOrderDetails getWorkOrderDetails() {
        return this.workOrderDetails;
    }

    public final Estimate getEstimate() {
        return this.estimate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailsAndEstimateResult(WorkOrderDetailsError error) {
        this(error, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(error, "error");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailsAndEstimateResult(EstimateError error) {
        this(null, error, null, null, 13, null);
        Intrinsics.checkNotNullParameter(error, "error");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailsAndEstimateResult(WorkOrderDetails workOrderDetails, Estimate estimate) {
        this(null, null, workOrderDetails, estimate);
        Intrinsics.checkNotNullParameter(workOrderDetails, "workOrderDetails");
    }

    public final boolean hasError() {
        return (this.workOrderDetailsError == null && this.estimateError == null) ? false : true;
    }
}
