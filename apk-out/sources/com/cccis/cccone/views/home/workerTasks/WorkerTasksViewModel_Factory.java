package com.cccis.cccone.views.home.workerTasks;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkerTasksViewModel_Factory implements Factory<WorkerTasksViewModel> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<ITasksServiceFactory> taskServiceFactoryProvider;
    private final Provider<IWorkfileSearchService> wfSearchServiceProvider;

    private WorkerTasksViewModel_Factory(Provider<IWorkfileSearchService> provider, Provider<AppViewModel> provider2, Provider<ITasksServiceFactory> provider3) {
        this.wfSearchServiceProvider = provider;
        this.appViewModelProvider = provider2;
        this.taskServiceFactoryProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkerTasksViewModel get() {
        return newInstance(this.wfSearchServiceProvider.get(), this.appViewModelProvider.get(), this.taskServiceFactoryProvider.get());
    }

    public static WorkerTasksViewModel_Factory create(Provider<IWorkfileSearchService> provider, Provider<AppViewModel> provider2, Provider<ITasksServiceFactory> provider3) {
        return new WorkerTasksViewModel_Factory(provider, provider2, provider3);
    }

    public static WorkerTasksViewModel newInstance(IWorkfileSearchService iWorkfileSearchService, AppViewModel appViewModel, ITasksServiceFactory iTasksServiceFactory) {
        return new WorkerTasksViewModel(iWorkfileSearchService, appViewModel, iTasksServiceFactory);
    }
}
