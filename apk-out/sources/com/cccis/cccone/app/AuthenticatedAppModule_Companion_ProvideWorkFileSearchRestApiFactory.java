package com.cccis.cccone.app;

import com.cccis.cccone.services.workfile.WorkFileSearchRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideWorkFileSearchRestApiFactory implements Factory<WorkFileSearchRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideWorkFileSearchRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkFileSearchRestApi get() {
        return provideWorkFileSearchRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideWorkFileSearchRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideWorkFileSearchRestApiFactory(provider);
    }

    public static WorkFileSearchRestApi provideWorkFileSearchRestApi(Retrofit retrofit) {
        return (WorkFileSearchRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideWorkFileSearchRestApi(retrofit));
    }
}
