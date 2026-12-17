package com.cccis.cccone.views;

import com.cccis.cccone.services.worker.WorkerRestAPI;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedActivityModule_Companion_ProvideWorkerRestApiFactory implements Factory<WorkerRestAPI> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedActivityModule_Companion_ProvideWorkerRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkerRestAPI get() {
        return provideWorkerRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedActivityModule_Companion_ProvideWorkerRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedActivityModule_Companion_ProvideWorkerRestApiFactory(provider);
    }

    public static WorkerRestAPI provideWorkerRestApi(Retrofit retrofit) {
        return (WorkerRestAPI) Preconditions.checkNotNullFromProvides(AuthenticatedActivityModule.INSTANCE.provideWorkerRestApi(retrofit));
    }
}
