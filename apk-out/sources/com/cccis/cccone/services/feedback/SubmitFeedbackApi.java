package com.cccis.cccone.services.feedback;

import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: SubmitFeedbackService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/feedback/SubmitFeedbackApi;", "", "submitFeedbackAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "request", "Lcom/cccis/cccone/services/feedback/SubmitFeedbackRequest;", "(Lcom/cccis/cccone/services/feedback/SubmitFeedbackRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SubmitFeedbackApi {
    @POST("api/rfmobile/feedback")
    Object submitFeedbackAsync(@Body SubmitFeedbackRequest submitFeedbackRequest, Continuation<? super ApiResult<Object>> continuation);
}
