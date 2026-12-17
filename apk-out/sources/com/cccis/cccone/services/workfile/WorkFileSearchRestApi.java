package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: WorkFileSearchRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkFileSearchRestApi;", "", "searchAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchAssignedAsync", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkFileSearchRestApi {
    @GET("api/rfmobile/workfiles/{repairFacilityId}/assigned")
    Object searchAssignedAsync(@Path("repairFacilityId") int i, Continuation<? super ApiResult<WorkfileSearchResults>> continuation);

    @GET("api/rfmobile/workfiles/{repairFacilityId}")
    Object searchAsync(@Path("repairFacilityId") int i, Continuation<? super ApiResult<WorkfileSearchResults>> continuation);
}
