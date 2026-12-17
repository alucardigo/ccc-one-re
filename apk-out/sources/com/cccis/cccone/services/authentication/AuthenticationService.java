package com.cccis.cccone.services.authentication;

import com.cccis.cccone.p002domainobjects.AuthenticationRequest;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.authentication.LogoutResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AuthenticationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011R\u0012\u0010\u0004\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/authentication/AuthenticationService;", "", "clearCachedCredentials", "", "isAuthenticationRequired", "()Z", "authenticateAsync", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "authenticationRequest", "Lcom/cccis/cccone/domainobjects/AuthenticationRequest;", "(Lcom/cccis/cccone/domainobjects/AuthenticationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSessionExpired", "", "isExpired", "didAuthenticateToday", "logoutAsync", "Lcom/cccis/cccone/domainobjects/authentication/LogoutResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AuthenticationService {
    Object authenticateAsync(AuthenticationRequest authenticationRequest, Continuation<? super AuthenticationResponse> continuation);

    boolean clearCachedCredentials();

    boolean didAuthenticateToday();

    boolean isAuthenticationRequired();

    Object logoutAsync(Continuation<? super LogoutResponse> continuation);

    void setSessionExpired(boolean isExpired);
}
