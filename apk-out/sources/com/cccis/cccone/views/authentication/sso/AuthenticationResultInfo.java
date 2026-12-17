package com.cccis.cccone.views.authentication.sso;

import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SSOViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/authentication/sso/AuthenticationResultInfo;", "", "token", "Lcom/okta/authfoundation/credential/Token;", "authenticationResponse", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "<init>", "(Lcom/okta/authfoundation/credential/Token;Lcom/cccis/cccone/domainobjects/AuthenticationResponse;)V", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "getAuthenticationResponse", "()Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationResultInfo {
    public static final int $stable = 8;
    private final AuthenticationResponse authenticationResponse;
    private final Token token;

    public AuthenticationResultInfo(Token token, AuthenticationResponse authenticationResponse) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
        this.token = token;
        this.authenticationResponse = authenticationResponse;
    }

    public final AuthenticationResponse getAuthenticationResponse() {
        return this.authenticationResponse;
    }

    public final Token getToken() {
        return this.token;
    }
}
