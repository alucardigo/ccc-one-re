package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileLockPromptProvider_Factory implements Factory<WorkfileLockPromptProvider> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AppViewModel> appViewModelProvider;

    private WorkfileLockPromptProvider_Factory(Provider<IAnalyticsService> provider, Provider<AppViewModel> provider2) {
        this.analyticsServiceProvider = provider;
        this.appViewModelProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfileLockPromptProvider get() {
        return newInstance(this.analyticsServiceProvider.get(), this.appViewModelProvider.get());
    }

    public static WorkfileLockPromptProvider_Factory create(Provider<IAnalyticsService> provider, Provider<AppViewModel> provider2) {
        return new WorkfileLockPromptProvider_Factory(provider, provider2);
    }

    public static WorkfileLockPromptProvider newInstance(IAnalyticsService iAnalyticsService, AppViewModel appViewModel) {
        return new WorkfileLockPromptProvider(iAnalyticsService, appViewModel);
    }
}
