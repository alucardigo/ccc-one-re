package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory implements Factory<IEstimatingService> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<EstimatingApiProvider> estimatingApiProvider;
    private final Provider<EstimatingSessionManager> estimatingSessionManagerProvider;
    private final Provider<WorkfileLockPromptProvider> workfileLockPromptProvider;
    private final Provider<WorkFile> workfileProvider;

    private WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory(Provider<WorkFile> provider, Provider<IAnalyticsService> provider2, Provider<EstimatingApiProvider> provider3, Provider<EstimatingSessionManager> provider4, Provider<AppViewModel> provider5, Provider<WorkfileLockPromptProvider> provider6) {
        this.workfileProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.estimatingApiProvider = provider3;
        this.estimatingSessionManagerProvider = provider4;
        this.appViewModelProvider = provider5;
        this.workfileLockPromptProvider = provider6;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IEstimatingService get() {
        return provideEstimatingService(this.workfileProvider.get(), this.analyticsServiceProvider.get(), this.estimatingApiProvider.get(), this.estimatingSessionManagerProvider.get(), this.appViewModelProvider.get(), this.workfileLockPromptProvider.get());
    }

    public static WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory create(Provider<WorkFile> provider, Provider<IAnalyticsService> provider2, Provider<EstimatingApiProvider> provider3, Provider<EstimatingSessionManager> provider4, Provider<AppViewModel> provider5, Provider<WorkfileLockPromptProvider> provider6) {
        return new WorkfileCommonModule_Companion_ProvideEstimatingServiceFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static IEstimatingService provideEstimatingService(WorkFile workFile, IAnalyticsService iAnalyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, AppViewModel appViewModel, WorkfileLockPromptProvider workfileLockPromptProvider) {
        return (IEstimatingService) Preconditions.checkNotNullFromProvides(WorkfileCommonModule.INSTANCE.provideEstimatingService(workFile, iAnalyticsService, estimatingApiProvider, estimatingSessionManager, appViewModel, workfileLockPromptProvider));
    }
}
