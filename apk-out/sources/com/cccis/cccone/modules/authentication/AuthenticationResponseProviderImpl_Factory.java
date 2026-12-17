package com.cccis.cccone.modules.authentication;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticationResponseProviderImpl_Factory implements Factory<AuthenticationResponseProviderImpl> {
    private final Provider<Context> contextProvider;

    private AuthenticationResponseProviderImpl_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AuthenticationResponseProviderImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static AuthenticationResponseProviderImpl_Factory create(Provider<Context> provider) {
        return new AuthenticationResponseProviderImpl_Factory(provider);
    }

    public static AuthenticationResponseProviderImpl newInstance(Context context) {
        return new AuthenticationResponseProviderImpl(context);
    }
}
