package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.content.res.AssetManager;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.jumpstart.IJumpStartService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class JumpStartModule_Companion_ProvideJumpStartServiceFactory implements Factory<IJumpStartService> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<IEstimatingService> estimatingServiceProvider;
    private final Provider<IPerfTrace> jsPerfTracerProvider;
    private final Provider<UserSettingsService> settingsServiceProvider;
    private final Provider<WorkFile> workFileProvider;

    private JumpStartModule_Companion_ProvideJumpStartServiceFactory(Provider<WorkFile> provider, Provider<UserSettingsService> provider2, Provider<AssetManager> provider3, Provider<IEstimatingService> provider4, Provider<IAnalyticsService> provider5, Provider<IPerfTrace> provider6) {
        this.workFileProvider = provider;
        this.settingsServiceProvider = provider2;
        this.assetManagerProvider = provider3;
        this.estimatingServiceProvider = provider4;
        this.analyticsServiceProvider = provider5;
        this.jsPerfTracerProvider = provider6;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IJumpStartService get() {
        return provideJumpStartService(this.workFileProvider.get(), this.settingsServiceProvider.get(), this.assetManagerProvider.get(), this.estimatingServiceProvider.get(), this.analyticsServiceProvider.get(), this.jsPerfTracerProvider.get());
    }

    public static JumpStartModule_Companion_ProvideJumpStartServiceFactory create(Provider<WorkFile> provider, Provider<UserSettingsService> provider2, Provider<AssetManager> provider3, Provider<IEstimatingService> provider4, Provider<IAnalyticsService> provider5, Provider<IPerfTrace> provider6) {
        return new JumpStartModule_Companion_ProvideJumpStartServiceFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static IJumpStartService provideJumpStartService(WorkFile workFile, UserSettingsService userSettingsService, AssetManager assetManager, IEstimatingService iEstimatingService, IAnalyticsService iAnalyticsService, IPerfTrace iPerfTrace) {
        return (IJumpStartService) Preconditions.checkNotNullFromProvides(JumpStartModule.INSTANCE.provideJumpStartService(workFile, userSettingsService, assetManager, iEstimatingService, iAnalyticsService, iPerfTrace));
    }
}
