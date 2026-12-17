package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideMyAccountCacheFactory implements Factory<MyAccountCache> {
    private final Provider<Context> contextProvider;

    private AuthenticatedAppModule_Companion_ProvideMyAccountCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MyAccountCache get() {
        return provideMyAccountCache(this.contextProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideMyAccountCacheFactory create(Provider<Context> provider) {
        return new AuthenticatedAppModule_Companion_ProvideMyAccountCacheFactory(provider);
    }

    public static MyAccountCache provideMyAccountCache(Context context) {
        return (MyAccountCache) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideMyAccountCache(context));
    }
}
