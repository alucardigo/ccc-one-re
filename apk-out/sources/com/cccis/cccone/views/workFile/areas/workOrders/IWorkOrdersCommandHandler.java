package com.cccis.cccone.views.workFile.areas.workOrders;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkOrdersViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JA\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersCommandHandler;", "", "loadWorkOrderDetails", "", "laborAssignmentId", "", "workerName", "", "shouldShowAssignedHours", "", "workerType", "", "teamType", "payType", "(JLjava/lang/String;ZILjava/lang/Integer;Ljava/lang/Integer;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkOrdersCommandHandler {
    void loadWorkOrderDetails(long laborAssignmentId, String workerName, boolean shouldShowAssignedHours, int workerType, Integer teamType, Integer payType);
}
