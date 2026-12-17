package com.cccis.cccone.app;

import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideJumpstartPerfTracerFactory implements Factory<IPerfTrace> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;

    private AuthenticatedAppModule_Companion_ProvideJumpstartPerfTracerFactory(Provider<IAnalyticsService> provider) {
        this.analyticsServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IPerfTrace get() {
        return provideJumpstartPerfTracer(this.analyticsServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideJumpstartPerfTracerFactory create(Provider<IAnalyticsService> provider) {
        return new AuthenticatedAppModule_Companion_ProvideJumpstartPerfTracerFactory(provider);
    }

    public static IPerfTrace provideJumpstartPerfTracer(IAnalyticsService iAnalyticsService) {
        return (IPerfTrace) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideJumpstartPerfTracer(iAnalyticsService));
    }
}
