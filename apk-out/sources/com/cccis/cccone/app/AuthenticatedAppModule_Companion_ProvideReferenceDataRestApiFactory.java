package com.cccis.cccone.app;

import com.cccis.cccone.services.referenceData.ReferenceDataRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideReferenceDataRestApiFactory implements Factory<ReferenceDataRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideReferenceDataRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ReferenceDataRestApi get() {
        return provideReferenceDataRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideReferenceDataRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideReferenceDataRestApiFactory(provider);
    }

    public static ReferenceDataRestApi provideReferenceDataRestApi(Retrofit retrofit) {
        return (ReferenceDataRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideReferenceDataRestApi(retrofit));
    }
}
