package com.cccis.cccone.app;

import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.services.repairerSettings.ICoreRepairerSettingsService;
import com.cccis.framework.core.common.caching.FileSystemCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideCoreRepairerSettingsServiceFactory implements Factory<ICoreRepairerSettingsService> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<OneCoreApiProvider> corePayrollMgmtApiProvider;
    private final Provider<FileSystemCache<?>> fileSystemCacheProvider;

    private AuthenticatedAppModule_Companion_ProvideCoreRepairerSettingsServiceFactory(Provider<AppViewModel> provider, Provider<OneCoreApiProvider> provider2, Provider<FileSystemCache<?>> provider3) {
        this.appViewModelProvider = provider;
        this.corePayrollMgmtApiProvider = provider2;
        this.fileSystemCacheProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ICoreRepairerSettingsService get() {
        return provideCoreRepairerSettingsService(this.appViewModelProvider.get(), this.corePayrollMgmtApiProvider.get(), this.fileSystemCacheProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideCoreRepairerSettingsServiceFactory create(Provider<AppViewModel> provider, Provider<OneCoreApiProvider> provider2, Provider<FileSystemCache<?>> provider3) {
        return new AuthenticatedAppModule_Companion_ProvideCoreRepairerSettingsServiceFactory(provider, provider2, provider3);
    }

    public static ICoreRepairerSettingsService provideCoreRepairerSettingsService(AppViewModel appViewModel, OneCoreApiProvider oneCoreApiProvider, FileSystemCache<?> fileSystemCache) {
        return (ICoreRepairerSettingsService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideCoreRepairerSettingsService(appViewModel, oneCoreApiProvider, fileSystemCache));
    }
}
