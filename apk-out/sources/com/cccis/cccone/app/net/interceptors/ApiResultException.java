package com.cccis.cccone.app.net.interceptors;

import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: ApiResultInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u0002H\f\"\u0006\b\u0000\u0010\f\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/ApiResultException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "apiResultJson", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getApiResultJson", "()Ljava/lang/String;", "getApiResult", "T", "()Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApiResultException extends CCCException {
    public static final int $stable = 8;
    private final String apiResultJson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiResultException(String str, String apiResultJson, Throwable innerEx) {
        super(str, innerEx);
        Intrinsics.checkNotNullParameter(apiResultJson, "apiResultJson");
        Intrinsics.checkNotNullParameter(innerEx, "innerEx");
        this.apiResultJson = apiResultJson;
    }

    public final String getApiResultJson() {
        return this.apiResultJson;
    }

    public final /* synthetic */ <T> T getApiResult() {
        JsonSerializer jsonSerializer = new JsonSerializer();
        String apiResultJson = getApiResultJson();
        Intrinsics.needClassReification();
        return (T) jsonSerializer.deserialize(apiResultJson, new TypeToken<T>() { // from class: com.cccis.cccone.app.net.interceptors.ApiResultException.getApiResult.1
        }.getType());
    }
}
