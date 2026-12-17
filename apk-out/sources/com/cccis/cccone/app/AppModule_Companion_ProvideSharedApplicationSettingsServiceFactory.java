package com.cccis.cccone.app;

import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideSharedApplicationSettingsServiceFactory implements Factory<IApplicationSettingsService> {
    private final Provider<ApplicationSettingsService> applicationSettingsServiceProvider;

    private AppModule_Companion_ProvideSharedApplicationSettingsServiceFactory(Provider<ApplicationSettingsService> provider) {
        this.applicationSettingsServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IApplicationSettingsService get() {
        return provideSharedApplicationSettingsService(this.applicationSettingsServiceProvider.get());
    }

    public static AppModule_Companion_ProvideSharedApplicationSettingsServiceFactory create(Provider<ApplicationSettingsService> provider) {
        return new AppModule_Companion_ProvideSharedApplicationSettingsServiceFactory(provider);
    }

    public static IApplicationSettingsService provideSharedApplicationSettingsService(ApplicationSettingsService applicationSettingsService) {
        return (IApplicationSettingsService) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSharedApplicationSettingsService(applicationSettingsService));
    }
}
