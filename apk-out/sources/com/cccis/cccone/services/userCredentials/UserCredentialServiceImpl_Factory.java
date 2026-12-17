package com.cccis.cccone.services.userCredentials;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class UserCredentialServiceImpl_Factory implements Factory<UserCredentialServiceImpl> {
    private final Provider<Context> contextProvider;

    private UserCredentialServiceImpl_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UserCredentialServiceImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static UserCredentialServiceImpl_Factory create(Provider<Context> provider) {
        return new UserCredentialServiceImpl_Factory(provider);
    }

    public static UserCredentialServiceImpl newInstance(Context context) {
        return new UserCredentialServiceImpl(context);
    }
}
