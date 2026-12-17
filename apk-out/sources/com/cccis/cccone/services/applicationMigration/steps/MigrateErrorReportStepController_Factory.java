package com.cccis.cccone.services.applicationMigration.steps;

import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MigrateErrorReportStepController_Factory implements Factory<MigrateErrorReportStepController> {
    private final Provider<ApplicationSettingsService> appSettingsServiceProvider;
    private final Provider<SecureFileSystemCache<?>> fsCacheProvider;

    private MigrateErrorReportStepController_Factory(Provider<SecureFileSystemCache<?>> provider, Provider<ApplicationSettingsService> provider2) {
        this.fsCacheProvider = provider;
        this.appSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MigrateErrorReportStepController get() {
        return newInstance(this.fsCacheProvider.get(), this.appSettingsServiceProvider.get());
    }

    public static MigrateErrorReportStepController_Factory create(Provider<SecureFileSystemCache<?>> provider, Provider<ApplicationSettingsService> provider2) {
        return new MigrateErrorReportStepController_Factory(provider, provider2);
    }

    public static MigrateErrorReportStepController newInstance(SecureFileSystemCache<?> secureFileSystemCache, ApplicationSettingsService applicationSettingsService) {
        return new MigrateErrorReportStepController(secureFileSystemCache, applicationSettingsService);
    }
}
