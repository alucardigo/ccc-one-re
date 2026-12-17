package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.OpportunityCreateRequest;
import com.cccis.cccone.p002domainobjects.Parts;
import com.cccis.cccone.p002domainobjects.RepairPhaseUpdateRequest;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemUpdateRequest;
import com.cccis.cccone.p002domainobjects.WorkOrder;
import com.cccis.cccone.p002domainobjects.WorkOrderDetails;
import com.cccis.cccone.p002domainobjects.WorkfileUpdateRequest;
import com.cccis.cccone.p002domainobjects.WorkfileWithLockResponse;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: WorkFileRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0018\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u001cH§@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u001fH§@¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\b\b\u0001\u0010\u0014\u001a\u00020#H§@¢\u0006\u0002\u0010$¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "", "getWorkFileAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workFileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEstimateAsync", "Lcom/cccis/cccone/domainobjects/Estimate;", "getPartsAsync", "Lcom/cccis/cccone/domainobjects/Parts;", "getWorkOrdersAsync", "", "Lcom/cccis/cccone/domainobjects/WorkOrder;", "getWorkOrdersDetailAsync", "Lcom/cccis/cccone/domainobjects/WorkOrderDetails;", "laborAssignmentId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOpportunityAsync", "request", "Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;", "(Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkFileAsync", "workFile", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkFileWithLockAsync", "Lcom/cccis/cccone/domainobjects/WorkfileWithLockResponse;", "Lcom/cccis/cccone/domainobjects/WorkfileUpdateRequest;", "(Lcom/cccis/cccone/domainobjects/WorkfileUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRepairPhaseAsync", "Lcom/cccis/cccone/domainobjects/RepairPhaseUpdateRequest;", "(Lcom/cccis/cccone/domainobjects/RepairPhaseUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSopItemAsync", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemUpdateRequest;", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItemUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkFileRestApi {
    @POST("api/rfmobile/workfile")
    Object createOpportunityAsync(@Body OpportunityCreateRequest opportunityCreateRequest, Continuation<? super ApiResult<WorkFile>> continuation);

    @GET("api/rfmobile/workfile/{workFileId}/estimate")
    Object getEstimateAsync(@Path("workFileId") long j, Continuation<? super ApiResult<Estimate>> continuation);

    @GET("api/rfmobile/workfile/{workFileId}/partstatus")
    Object getPartsAsync(@Path("workFileId") long j, Continuation<? super ApiResult<Parts>> continuation);

    @GET("api/rfmobile/workfile/{workFileId}")
    Object getWorkFileAsync(@Path("workFileId") long j, Continuation<? super ApiResult<WorkFile>> continuation);

    @GET("api/rfmobile/workfile/{workFileId}/workorders")
    Object getWorkOrdersAsync(@Path("workFileId") long j, Continuation<? super ApiResult<List<WorkOrder>>> continuation);

    @GET("api/rfmobile/workfile/{workFileId}/workorder/{laborAssignmentId}")
    Object getWorkOrdersDetailAsync(@Path("workFileId") long j, @Path("laborAssignmentId") long j2, Continuation<? super ApiResult<WorkOrderDetails>> continuation);

    @POST("api/rfmobile/workfile/phase")
    Object updateRepairPhaseAsync(@Body RepairPhaseUpdateRequest repairPhaseUpdateRequest, Continuation<? super ApiResult<WorkFile>> continuation);

    @POST("api/rfmobile/workfile/updateSopItem")
    Object updateSopItemAsync(@Body WorkFileSopItemUpdateRequest workFileSopItemUpdateRequest, Continuation<? super ApiResult<WorkFileSopItem>> continuation);

    @POST("api/rfmobile/workfile/update2")
    Object updateWorkFileAsync(@Body WorkFile workFile, Continuation<? super ApiResult<WorkFile>> continuation);

    @POST("api/rfmobile/workfile/updateWithLock")
    Object updateWorkFileWithLockAsync(@Body WorkfileUpdateRequest workfileUpdateRequest, Continuation<? super ApiResult<WorkfileWithLockResponse>> continuation);
}
