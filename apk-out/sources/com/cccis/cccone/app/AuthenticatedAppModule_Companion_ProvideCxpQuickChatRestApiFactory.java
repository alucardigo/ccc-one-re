package com.cccis.cccone.app;

import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideCxpQuickChatRestApiFactory implements Factory<CxpQuickChatApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideCxpQuickChatRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CxpQuickChatApi get() {
        return provideCxpQuickChatRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideCxpQuickChatRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideCxpQuickChatRestApiFactory(provider);
    }

    public static CxpQuickChatApi provideCxpQuickChatRestApi(Retrofit retrofit) {
        return (CxpQuickChatApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideCxpQuickChatRestApi(retrofit));
    }
}
