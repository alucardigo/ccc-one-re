package com.cccis.cccone.services.worker;

import com.cccis.cccone.p002domainobjects.worker.Worker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkerService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/worker/IWorkerService;", "", "getEmployeeInfo", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEmployeeInfo", "", "worker", "(Lcom/cccis/cccone/domainobjects/worker/Worker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkerService {
    Object getEmployeeInfo(int i, Continuation<? super Worker> continuation) throws WorkerServiceError;

    Object updateEmployeeInfo(Worker worker, Continuation<? super Unit> continuation) throws WorkerServiceError;
}
