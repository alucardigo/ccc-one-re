package com.cccis.cccone.app;

import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.services.totalLoss.ITotalLossService;
import com.cccis.cccone.services.totalLoss.TotalLossRestApi;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideTotalLossServiceFactory implements Factory<ITotalLossService> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<BackgroundTaskServiceConnection> backgroundTaskServiceConnectionProvider;
    private final Provider<TotalLossRestApi> totalLossRestApiProvider;

    private AuthenticatedAppModule_Companion_ProvideTotalLossServiceFactory(Provider<BackgroundTaskServiceConnection> provider, Provider<TotalLossRestApi> provider2, Provider<IAnalyticsService> provider3) {
        this.backgroundTaskServiceConnectionProvider = provider;
        this.totalLossRestApiProvider = provider2;
        this.analyticsServiceProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ITotalLossService get() {
        return provideTotalLossService(this.backgroundTaskServiceConnectionProvider.get(), this.totalLossRestApiProvider.get(), this.analyticsServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideTotalLossServiceFactory create(Provider<BackgroundTaskServiceConnection> provider, Provider<TotalLossRestApi> provider2, Provider<IAnalyticsService> provider3) {
        return new AuthenticatedAppModule_Companion_ProvideTotalLossServiceFactory(provider, provider2, provider3);
    }

    public static ITotalLossService provideTotalLossService(BackgroundTaskServiceConnection backgroundTaskServiceConnection, TotalLossRestApi totalLossRestApi, IAnalyticsService iAnalyticsService) {
        return (ITotalLossService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideTotalLossService(backgroundTaskServiceConnection, totalLossRestApi, iAnalyticsService));
    }
}
