package com.cccis.cccone.services.passcode;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PasscodeServiceImpl_Factory implements Factory<PasscodeServiceImpl> {
    private final Provider<Context> contextProvider;

    private PasscodeServiceImpl_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PasscodeServiceImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static PasscodeServiceImpl_Factory create(Provider<Context> provider) {
        return new PasscodeServiceImpl_Factory(provider);
    }

    public static PasscodeServiceImpl newInstance(Context context) {
        return new PasscodeServiceImpl(context);
    }
}
