package com.cccis.cccone.services.notification;

import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushNotificationService_Factory implements Factory<PushNotificationService> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;

    private PushNotificationService_Factory(Provider<IAnalyticsService> provider) {
        this.analyticsServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PushNotificationService get() {
        return newInstance(this.analyticsServiceProvider.get());
    }

    public static PushNotificationService_Factory create(Provider<IAnalyticsService> provider) {
        return new PushNotificationService_Factory(provider);
    }

    public static PushNotificationService newInstance(IAnalyticsService iAnalyticsService) {
        return new PushNotificationService(iAnalyticsService);
    }
}
