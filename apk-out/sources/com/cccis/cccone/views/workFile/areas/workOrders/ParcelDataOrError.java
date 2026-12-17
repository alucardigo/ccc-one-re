package com.cccis.cccone.views.workFile.areas.workOrders;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.services.workfile.WorkfileError;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrdersViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/ParcelDataOrError;", "Lcom/cccis/cccone/app/async/ResultXor;", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/WorkfileError;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/services/workfile/WorkfileError;)V", "getResult", "()Ljava/util/List;", "getError", "()Lcom/cccis/cccone/services/workfile/WorkfileError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParcelDataOrError extends ResultXor<List<? extends WorkOrderDetailsFinalItemDto>> {
    public static final int $stable = 8;
    private final WorkfileError error;
    private final List<WorkOrderDetailsFinalItemDto> result;

    /* JADX WARN: Multi-variable type inference failed */
    public ParcelDataOrError() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParcelDataOrError copy$default(ParcelDataOrError parcelDataOrError, List list, WorkfileError workfileError, int i, Object obj) {
        if ((i & 1) != 0) {
            list = parcelDataOrError.result;
        }
        if ((i & 2) != 0) {
            workfileError = parcelDataOrError.error;
        }
        return parcelDataOrError.copy(list, workfileError);
    }

    public final List<WorkOrderDetailsFinalItemDto> component1() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkfileError getError() {
        return this.error;
    }

    public final ParcelDataOrError copy(List<WorkOrderDetailsFinalItemDto> result, WorkfileError error) {
        return new ParcelDataOrError(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParcelDataOrError)) {
            return false;
        }
        ParcelDataOrError parcelDataOrError = (ParcelDataOrError) other;
        return Intrinsics.areEqual(this.result, parcelDataOrError.result) && Intrinsics.areEqual(this.error, parcelDataOrError.error);
    }

    public int hashCode() {
        List<WorkOrderDetailsFinalItemDto> list = this.result;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        WorkfileError workfileError = this.error;
        return iHashCode + (workfileError != null ? workfileError.hashCode() : 0);
    }

    public String toString() {
        return "ParcelDataOrError(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ ParcelDataOrError(List list, WorkfileError workfileError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : workfileError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public List<WorkOrderDetailsFinalItemDto> getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public WorkfileError getError() {
        return this.error;
    }

    public ParcelDataOrError(List<WorkOrderDetailsFinalItemDto> list, WorkfileError workfileError) {
        super(list, workfileError);
        this.result = list;
        this.error = workfileError;
    }
}
