package com.cccis.cccone.events;

import com.cccis.cccone.p002domainobjects.AuthenticationResponse;

/* JADX INFO: loaded from: classes6.dex */
public class UserReauthenticatedEvent {
    private final AuthenticationResponse authenticationResponse;

    public UserReauthenticatedEvent(AuthenticationResponse authenticationResponse) {
        this.authenticationResponse = authenticationResponse;
    }

    public AuthenticationResponse getAuthenticationResponse() {
        return this.authenticationResponse;
    }
}
