package com.cccis.cccone.services.user_profile_service;

import com.cccis.cccone.p002domainobjects.ServiceWriterPhotoUpsertRequest;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: compiled from: UpdatePhotoRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/user_profile_service/UpdatePhotoRestApi;", "", "upsertImageAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "request", "Lcom/cccis/cccone/domainobjects/ServiceWriterPhotoUpsertRequest;", "(Lcom/cccis/cccone/domainobjects/ServiceWriterPhotoUpsertRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UpdatePhotoRestApi {
    @Headers({"Content-Type: application/json"})
    @POST("api/rfmobile/worker/updatePhoto")
    Object upsertImageAsync(@Body ServiceWriterPhotoUpsertRequest serviceWriterPhotoUpsertRequest, Continuation<? super ApiResult<Object>> continuation);
}
