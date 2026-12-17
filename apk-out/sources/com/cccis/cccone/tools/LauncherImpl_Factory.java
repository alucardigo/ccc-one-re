package com.cccis.cccone.tools;

import android.content.Context;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class LauncherImpl_Factory implements Factory<LauncherImpl> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<Context> contextProvider;

    private LauncherImpl_Factory(Provider<Context> provider, Provider<IAnalyticsService> provider2) {
        this.contextProvider = provider;
        this.analyticsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public LauncherImpl get() {
        return newInstance(this.contextProvider.get(), this.analyticsServiceProvider.get());
    }

    public static LauncherImpl_Factory create(Provider<Context> provider, Provider<IAnalyticsService> provider2) {
        return new LauncherImpl_Factory(provider, provider2);
    }

    public static LauncherImpl newInstance(Context context, IAnalyticsService iAnalyticsService) {
        return new LauncherImpl(context, iAnalyticsService);
    }
}
