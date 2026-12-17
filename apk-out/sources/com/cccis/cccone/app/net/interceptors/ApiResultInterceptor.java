package com.cccis.cccone.app.net.interceptors;

import com.cccis.cccone.app.net.CCCHttpException;
import com.cccis.cccone.constants.Strings;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.google.gson.Gson;
import io.ktor.http.ContentType;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ApiResultInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/ApiResultInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApiResultInterceptor implements Interceptor {
    public static final int $stable = 0;
    private static final String INVALID_SESSION = "Invalid Session.";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        MediaType mediaType;
        MediaType mediaType2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            Response responseProceed = chain.proceed(chain.request());
            ResponseBody responseBodyBody = responseProceed.body();
            String strType = (responseBodyBody == null || (mediaType2 = responseBodyBody.getMediaType()) == null) ? null : mediaType2.type();
            ResponseBody responseBodyBody2 = responseProceed.body();
            String strSubtype = (responseBodyBody2 == null || (mediaType = responseBodyBody2.getMediaType()) == null) ? null : mediaType.subtype();
            if (Intrinsics.areEqual(strType, ContentType.Application.TYPE) && Intrinsics.areEqual(strSubtype, "json")) {
                String strString = responseProceed.peekBody(Long.MAX_VALUE).string();
                ApiResult apiResult = (ApiResult) new Gson().fromJson(strString, ApiResult.class);
                if (responseProceed.getIsSuccessful()) {
                    if (apiResult != null && apiResult.hasError()) {
                        throw new InterceptorException(apiResult.errorMessage, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
                    }
                } else if (responseProceed.code() == 401) {
                    if (apiResult != null) {
                        if (apiResult.getErrorCode() == 401) {
                            if (StringExtensionsKt.equalsIgnoreCase(apiResult.errorMessage, INVALID_SESSION)) {
                                throw new InterceptorException(apiResult.errorMessage, new InvalidServerSessionException());
                            }
                            String errorMessage = apiResult.getErrorMessage();
                            if (errorMessage == null) {
                                errorMessage = Strings.UNKNOWN_STRING;
                            }
                            Tracer.traceDebug("onUnauthorizedAccess->" + errorMessage, new Object[0]);
                            throw new InterceptorException(errorMessage, new ApiResultException(apiResult.errorMessage, strString, new CCCUnauthorizedException(errorMessage, apiResult.getErrorCode())));
                        }
                    } else {
                        throw new InterceptorException("An error occurred while handling authentication error.", new CCCUnauthorizedException("got unauthorized status but no response", 0, 2, null));
                    }
                }
            } else {
                if (strType == null && responseProceed.code() == 401) {
                    throw new InterceptorException("An error occurred while handling authentication error.", new CCCUnauthorizedException("got unauthorized status but no response", 0, 2, null));
                }
                if (responseProceed.code() == 204) {
                    throw new InterceptorException("An error occurred handling http response", new CCCHttpException(responseProceed.code(), "The http response is null or content type was not json", null, 4, null));
                }
            }
            return responseProceed;
        } catch (Exception e) {
            if (IOException.class.isInstance(e)) {
                throw e;
            }
            throw new InterceptorException("An error occurred processing APIResult", new CCCException("Failed to process APIResult", e));
        }
    }
}
