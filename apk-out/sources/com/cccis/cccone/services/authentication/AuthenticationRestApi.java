package com.cccis.cccone.services.authentication;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.p002domainobjects.AuthenticationRequest;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.authentication.LogoutRequest;
import com.cccis.cccone.p002domainobjects.authentication.LogoutResponse;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: AuthenticationRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\t\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/authentication/AuthenticationRestApi;", "", "getAuthenticationResponseAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "(Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticateAsync", "request", "Lcom/cccis/cccone/domainobjects/AuthenticationRequest;", "(Lcom/cccis/cccone/domainobjects/AuthenticationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logoutAsync", "Lcom/cccis/cccone/domainobjects/authentication/LogoutResponse;", "Lcom/cccis/cccone/domainobjects/authentication/LogoutRequest;", "(Lcom/cccis/cccone/domainobjects/authentication/LogoutRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AuthenticationRestApi {
    @POST("api/rfmobile/login")
    Object authenticateAsync(@Body AuthenticationRequest authenticationRequest, Continuation<? super ApiResult<AuthenticationResponse>> continuation);

    @POST("api/rfmobile/secure/login")
    Object getAuthenticationResponseAsync(@Body ClientInfo clientInfo, Continuation<? super ApiResult<AuthenticationResponse>> continuation);

    @POST("api/rfmobile/logout")
    Object logoutAsync(@Body LogoutRequest logoutRequest, Continuation<? super ApiResult<LogoutResponse>> continuation);
}
