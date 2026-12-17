package com.cccis.cccone.app;

import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.services.accounts.ICoreLaborAccountsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideCoreLaborAccountsServiceFactory implements Factory<ICoreLaborAccountsService> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<OneCoreApiProvider> corePayrollMgmtApiProvider;

    private AuthenticatedAppModule_Companion_ProvideCoreLaborAccountsServiceFactory(Provider<AppViewModel> provider, Provider<OneCoreApiProvider> provider2) {
        this.appViewModelProvider = provider;
        this.corePayrollMgmtApiProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ICoreLaborAccountsService get() {
        return provideCoreLaborAccountsService(this.appViewModelProvider.get(), this.corePayrollMgmtApiProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideCoreLaborAccountsServiceFactory create(Provider<AppViewModel> provider, Provider<OneCoreApiProvider> provider2) {
        return new AuthenticatedAppModule_Companion_ProvideCoreLaborAccountsServiceFactory(provider, provider2);
    }

    public static ICoreLaborAccountsService provideCoreLaborAccountsService(AppViewModel appViewModel, OneCoreApiProvider oneCoreApiProvider) {
        return (ICoreLaborAccountsService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideCoreLaborAccountsService(appViewModel, oneCoreApiProvider));
    }
}
