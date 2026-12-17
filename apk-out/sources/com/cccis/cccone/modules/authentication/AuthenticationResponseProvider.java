package com.cccis.cccone.modules.authentication;

import com.cccis.cccone.p002domainobjects.AuthenticationResponse;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthenticationResponseProvider {
    boolean clear();

    AuthenticationResponse getAuthenticationResponse();

    AuthenticationResponse requireAuthenticationResponse();

    void setAuthenticationResponse(AuthenticationResponse authenticationResponse);
}
