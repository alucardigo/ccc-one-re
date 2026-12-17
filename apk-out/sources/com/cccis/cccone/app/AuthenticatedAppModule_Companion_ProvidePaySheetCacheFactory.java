package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvidePaySheetCacheFactory implements Factory<PaysheetCache> {
    private final Provider<Context> contextProvider;

    private AuthenticatedAppModule_Companion_ProvidePaySheetCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PaysheetCache get() {
        return providePaySheetCache(this.contextProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvidePaySheetCacheFactory create(Provider<Context> provider) {
        return new AuthenticatedAppModule_Companion_ProvidePaySheetCacheFactory(provider);
    }

    public static PaysheetCache providePaySheetCache(Context context) {
        return (PaysheetCache) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.providePaySheetCache(context));
    }
}
