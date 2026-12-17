package com.cccis.cccone.views;

import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.services.worker.WorkerRestAPI;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityCoreModule_Companion_ProvideWorkerServiceFactory implements Factory<IWorkerService> {
    private final Provider<WorkerRestAPI> restApiProvider;

    private ActivityCoreModule_Companion_ProvideWorkerServiceFactory(Provider<WorkerRestAPI> provider) {
        this.restApiProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IWorkerService get() {
        return provideWorkerService(this.restApiProvider.get());
    }

    public static ActivityCoreModule_Companion_ProvideWorkerServiceFactory create(Provider<WorkerRestAPI> provider) {
        return new ActivityCoreModule_Companion_ProvideWorkerServiceFactory(provider);
    }

    public static IWorkerService provideWorkerService(WorkerRestAPI workerRestAPI) {
        return (IWorkerService) Preconditions.checkNotNullFromProvides(ActivityCoreModule.INSTANCE.provideWorkerService(workerRestAPI));
    }
}
