package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.p002domainobjects.WorkOrder;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkOrdersResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "", "Lcom/cccis/cccone/domainobjects/WorkOrder;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/WorkOrdersError;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/services/workfile/WorkOrdersError;)V", "getResult", "()Ljava/util/List;", "getError", "()Lcom/cccis/cccone/services/workfile/WorkOrdersError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkOrdersResult extends ResultXor<List<? extends WorkOrder>> {
    public static final int $stable = 8;
    private final WorkOrdersError error;
    private final List<WorkOrder> result;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkOrdersResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkOrdersResult copy$default(WorkOrdersResult workOrdersResult, List list, WorkOrdersError workOrdersError, int i, Object obj) {
        if ((i & 1) != 0) {
            list = workOrdersResult.result;
        }
        if ((i & 2) != 0) {
            workOrdersError = workOrdersResult.error;
        }
        return workOrdersResult.copy(list, workOrdersError);
    }

    public final List<WorkOrder> component1() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkOrdersError getError() {
        return this.error;
    }

    public final WorkOrdersResult copy(List<WorkOrder> result, WorkOrdersError error) {
        return new WorkOrdersResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOrdersResult)) {
            return false;
        }
        WorkOrdersResult workOrdersResult = (WorkOrdersResult) other;
        return Intrinsics.areEqual(this.result, workOrdersResult.result) && Intrinsics.areEqual(this.error, workOrdersResult.error);
    }

    public int hashCode() {
        List<WorkOrder> list = this.result;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        WorkOrdersError workOrdersError = this.error;
        return iHashCode + (workOrdersError != null ? workOrdersError.hashCode() : 0);
    }

    public String toString() {
        return "WorkOrdersResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ WorkOrdersResult(List list, WorkOrdersError workOrdersError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : workOrdersError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public List<WorkOrder> getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public WorkOrdersError getError() {
        return this.error;
    }

    public WorkOrdersResult(List<WorkOrder> list, WorkOrdersError workOrdersError) {
        super(list, workOrdersError);
        this.result = list;
        this.error = workOrdersError;
    }
}
