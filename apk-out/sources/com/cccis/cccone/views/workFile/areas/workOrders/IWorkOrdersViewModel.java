package com.cccis.cccone.views.workFile.areas.workOrders;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.workfile.WorkOrdersError;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WorkOrdersViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0013\u001a\u00020\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001b\u001a\u00020\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersViewModel;", "", "workOrdersLoadRequestCompleted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getWorkOrdersLoadRequestCompleted", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "workOrders", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderViewModel;", "getWorkOrders", "()Ljava/util/List;", "loadWorkOrdersAsync", "Lcom/cccis/cccone/services/workfile/WorkOrdersError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorkOrderDetails", "Lcom/cccis/cccone/views/workFile/areas/workOrders/ParcelDataOrError;", "laborAssignmentId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewLaborAsUnits", "", "getViewLaborAsUnits", "()Z", "userType", "Lcom/cccis/cccone/constants/EventNames$UserType;", "getUserType", "()Lcom/cccis/cccone/constants/EventNames$UserType;", "emptyWorkOrdersErrorText", "", "getEmptyWorkOrdersErrorText", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkOrdersViewModel {
    String getEmptyWorkOrdersErrorText();

    EventNames.UserType getUserType();

    boolean getViewLaborAsUnits();

    Object getWorkOrderDetails(long j, Continuation<? super ParcelDataOrError> continuation);

    List<WorkOrderViewModel> getWorkOrders();

    AtomicBoolean getWorkOrdersLoadRequestCompleted();

    Object loadWorkOrdersAsync(Continuation<? super WorkOrdersError> continuation);
}
