package com.cccis.cccone.app;

import com.cccis.cccone.services.workfile.WorkFileRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideWorkFileRestApiFactory implements Factory<WorkFileRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideWorkFileRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkFileRestApi get() {
        return provideWorkFileRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideWorkFileRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideWorkFileRestApiFactory(provider);
    }

    public static WorkFileRestApi provideWorkFileRestApi(Retrofit retrofit) {
        return (WorkFileRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideWorkFileRestApi(retrofit));
    }
}
