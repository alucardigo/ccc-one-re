package com.cccis.cccone.app;

import com.cccis.cccone.services.totalLoss.TotalLossRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideTotalLossRestApiFactory implements Factory<TotalLossRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideTotalLossRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TotalLossRestApi get() {
        return provideTotalLossRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideTotalLossRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideTotalLossRestApiFactory(provider);
    }

    public static TotalLossRestApi provideTotalLossRestApi(Retrofit retrofit) {
        return (TotalLossRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideTotalLossRestApi(retrofit));
    }
}
