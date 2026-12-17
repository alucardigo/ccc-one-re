package com.cccis.cccone.app;

import com.cccis.cccone.services.workfile.TasksRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideTasksRestApiFactory implements Factory<TasksRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideTasksRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TasksRestApi get() {
        return provideTasksRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideTasksRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideTasksRestApiFactory(provider);
    }

    public static TasksRestApi provideTasksRestApi(Retrofit retrofit) {
        return (TasksRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideTasksRestApi(retrofit));
    }
}
