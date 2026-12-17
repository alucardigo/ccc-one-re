package com.cccis.cccone.modules.error;

import com.cccis.cccone.modules.error.domainObjects.ErrorReport;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: ErrorReportingRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/modules/error/ErrorReportingRestApi;", "", "uploadErrorReportAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/modules/error/domainObjects/ErrorReport;", "errorReport", "(Lcom/cccis/cccone/modules/error/domainObjects/ErrorReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ErrorReportingRestApi {
    @POST("api/rfmobile/error")
    Object uploadErrorReportAsync(@Body ErrorReport errorReport, Continuation<? super ApiResult<ErrorReport>> continuation);
}
