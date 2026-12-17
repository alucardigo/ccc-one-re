package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.p002domainobjects.WorkOrderDetails;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkOrderDetailsResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "Lcom/cccis/cccone/domainobjects/WorkOrderDetails;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkOrderDetails;Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;)V", "getResult", "()Lcom/cccis/cccone/domainobjects/WorkOrderDetails;", "getError", "()Lcom/cccis/cccone/services/workfile/WorkOrderDetailsError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkOrderDetailsResult extends ResultXor<WorkOrderDetails> {
    public static final int $stable = 8;
    private final WorkOrderDetailsError error;
    private final WorkOrderDetails result;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkOrderDetailsResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ WorkOrderDetailsResult copy$default(WorkOrderDetailsResult workOrderDetailsResult, WorkOrderDetails workOrderDetails, WorkOrderDetailsError workOrderDetailsError, int i, Object obj) {
        if ((i & 1) != 0) {
            workOrderDetails = workOrderDetailsResult.result;
        }
        if ((i & 2) != 0) {
            workOrderDetailsError = workOrderDetailsResult.error;
        }
        return workOrderDetailsResult.copy(workOrderDetails, workOrderDetailsError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkOrderDetails getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkOrderDetailsError getError() {
        return this.error;
    }

    public final WorkOrderDetailsResult copy(WorkOrderDetails result, WorkOrderDetailsError error) {
        return new WorkOrderDetailsResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOrderDetailsResult)) {
            return false;
        }
        WorkOrderDetailsResult workOrderDetailsResult = (WorkOrderDetailsResult) other;
        return Intrinsics.areEqual(this.result, workOrderDetailsResult.result) && Intrinsics.areEqual(this.error, workOrderDetailsResult.error);
    }

    public int hashCode() {
        WorkOrderDetails workOrderDetails = this.result;
        int iHashCode = (workOrderDetails == null ? 0 : workOrderDetails.hashCode()) * 31;
        WorkOrderDetailsError workOrderDetailsError = this.error;
        return iHashCode + (workOrderDetailsError != null ? workOrderDetailsError.hashCode() : 0);
    }

    public String toString() {
        return "WorkOrderDetailsResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ WorkOrderDetailsResult(WorkOrderDetails workOrderDetails, WorkOrderDetailsError workOrderDetailsError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : workOrderDetails, (i & 2) != 0 ? null : workOrderDetailsError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public WorkOrderDetails getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public WorkOrderDetailsError getError() {
        return this.error;
    }

    public WorkOrderDetailsResult(WorkOrderDetails workOrderDetails, WorkOrderDetailsError workOrderDetailsError) {
        super(workOrderDetails, workOrderDetailsError);
        this.result = workOrderDetails;
        this.error = workOrderDetailsError;
    }
}
