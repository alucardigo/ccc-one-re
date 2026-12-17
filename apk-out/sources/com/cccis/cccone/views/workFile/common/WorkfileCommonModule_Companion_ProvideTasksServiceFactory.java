package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileCommonModule_Companion_ProvideTasksServiceFactory implements Factory<ITasksService> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<ITasksServiceFactory> factoryProvider;
    private final Provider<WorkFile> workfileProvider;

    private WorkfileCommonModule_Companion_ProvideTasksServiceFactory(Provider<WorkFile> provider, Provider<ITasksServiceFactory> provider2, Provider<AppViewModel> provider3) {
        this.workfileProvider = provider;
        this.factoryProvider = provider2;
        this.appViewModelProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ITasksService get() {
        return provideTasksService(this.workfileProvider.get(), this.factoryProvider.get(), this.appViewModelProvider.get());
    }

    public static WorkfileCommonModule_Companion_ProvideTasksServiceFactory create(Provider<WorkFile> provider, Provider<ITasksServiceFactory> provider2, Provider<AppViewModel> provider3) {
        return new WorkfileCommonModule_Companion_ProvideTasksServiceFactory(provider, provider2, provider3);
    }

    public static ITasksService provideTasksService(WorkFile workFile, ITasksServiceFactory iTasksServiceFactory, AppViewModel appViewModel) {
        return (ITasksService) Preconditions.checkNotNullFromProvides(WorkfileCommonModule.INSTANCE.provideTasksService(workFile, iTasksServiceFactory, appViewModel));
    }
}
