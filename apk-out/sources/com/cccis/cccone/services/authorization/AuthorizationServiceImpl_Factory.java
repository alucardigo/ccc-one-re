package com.cccis.cccone.services.authorization;

import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthorizationServiceImpl_Factory implements Factory<AuthorizationServiceImpl> {
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;

    private AuthorizationServiceImpl_Factory(Provider<AuthenticationResponseProvider> provider) {
        this.authenticationResponseProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AuthorizationServiceImpl get() {
        return newInstance(this.authenticationResponseProvider.get());
    }

    public static AuthorizationServiceImpl_Factory create(Provider<AuthenticationResponseProvider> provider) {
        return new AuthorizationServiceImpl_Factory(provider);
    }

    public static AuthorizationServiceImpl newInstance(AuthenticationResponseProvider authenticationResponseProvider) {
        return new AuthorizationServiceImpl(authenticationResponseProvider);
    }
}
