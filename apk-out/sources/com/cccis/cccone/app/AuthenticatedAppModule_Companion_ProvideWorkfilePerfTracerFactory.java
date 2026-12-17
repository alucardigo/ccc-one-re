package com.cccis.cccone.app;

import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideWorkfilePerfTracerFactory implements Factory<WorkfilePerfTracer> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;

    private AuthenticatedAppModule_Companion_ProvideWorkfilePerfTracerFactory(Provider<IAnalyticsService> provider) {
        this.analyticsServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfilePerfTracer get() {
        return provideWorkfilePerfTracer(this.analyticsServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideWorkfilePerfTracerFactory create(Provider<IAnalyticsService> provider) {
        return new AuthenticatedAppModule_Companion_ProvideWorkfilePerfTracerFactory(provider);
    }

    public static WorkfilePerfTracer provideWorkfilePerfTracer(IAnalyticsService iAnalyticsService) {
        return (WorkfilePerfTracer) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideWorkfilePerfTracer(iAnalyticsService));
    }
}
