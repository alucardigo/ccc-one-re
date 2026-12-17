package com.cccis.cccone.views.myPay.paySheet.assignments;

import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetAssignmentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "", "roNumber", "", "workOrderDetailsVM", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;)V", "getRoNumber", "()Ljava/lang/String;", "getWorkOrderDetailsVM", "()Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;", LinkHeader.Parameters.Title, "getTitle", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetAssignmentViewModel {
    public static final int $stable = 8;
    private final String roNumber;
    private final String title;
    private final WorkOrderDetailsViewModel workOrderDetailsVM;

    public PaysheetAssignmentViewModel(String roNumber, WorkOrderDetailsViewModel workOrderDetailsVM) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        Intrinsics.checkNotNullParameter(workOrderDetailsVM, "workOrderDetailsVM");
        this.roNumber = roNumber;
        this.workOrderDetailsVM = workOrderDetailsVM;
        this.title = "Assignment " + roNumber;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final WorkOrderDetailsViewModel getWorkOrderDetailsVM() {
        return this.workOrderDetailsVM;
    }

    public final String getTitle() {
        return this.title;
    }
}
