package com.cccis.cccone.xrfmobile.common.authentication;

import com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationResponseProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/authentication/AuthenticationResponseProvider;", "", "authenticationResponse", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;)V", "getAuthenticationResponse", "setAuthenticationResponse", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationResponseProvider {
    private AuthenticationResponse authenticationResponse;

    public AuthenticationResponseProvider(AuthenticationResponse authenticationResponse) {
        Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
        this.authenticationResponse = authenticationResponse;
    }

    public final AuthenticationResponse getAuthenticationResponse() {
        return this.authenticationResponse;
    }

    public final void setAuthenticationResponse(AuthenticationResponse authenticationResponse) {
        Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
        this.authenticationResponse = authenticationResponse;
    }
}
