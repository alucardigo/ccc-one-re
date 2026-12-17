package com.cccis.cccone.services.worker;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkerService_Factory implements Factory<WorkerService> {
    private final Provider<WorkerRestAPI> workerRestApiProvider;

    private WorkerService_Factory(Provider<WorkerRestAPI> provider) {
        this.workerRestApiProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkerService get() {
        return newInstance(this.workerRestApiProvider.get());
    }

    public static WorkerService_Factory create(Provider<WorkerRestAPI> provider) {
        return new WorkerService_Factory(provider);
    }

    public static WorkerService newInstance(WorkerRestAPI workerRestAPI) {
        return new WorkerService(workerRestAPI);
    }
}
