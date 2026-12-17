package com.cccis.cccone.services.worker;

import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: compiled from: WorkerRestAPI.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\t\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/worker/WorkerRestAPI;", "", "getWorkerInfo", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "repairFacilityID", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkerInfo", "request", "(Lcom/cccis/cccone/domainobjects/worker/Worker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkerRestAPI {
    @GET("api/rfmobile/worker/{repairFacilityID}")
    Object getWorkerInfo(@Path("repairFacilityID") int i, Continuation<? super ApiResult<Worker>> continuation);

    @PUT("api/rfmobile/worker")
    Object updateWorkerInfo(@Body Worker worker, Continuation<? super ApiResult<Object>> continuation);
}
