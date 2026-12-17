package com.cccis.cccone.app;

import com.cccis.cccone.app.net.BeamerApiProvider;
import com.cccis.cccone.services.beamer.IBeamerFeedService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideBeamerFeedServiceFactory implements Factory<IBeamerFeedService> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BeamerApiProvider> beamerApiProvider;

    private AuthenticatedAppModule_Companion_ProvideBeamerFeedServiceFactory(Provider<AppViewModel> provider, Provider<BeamerApiProvider> provider2) {
        this.appViewModelProvider = provider;
        this.beamerApiProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IBeamerFeedService get() {
        return provideBeamerFeedService(this.appViewModelProvider.get(), this.beamerApiProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideBeamerFeedServiceFactory create(Provider<AppViewModel> provider, Provider<BeamerApiProvider> provider2) {
        return new AuthenticatedAppModule_Companion_ProvideBeamerFeedServiceFactory(provider, provider2);
    }

    public static IBeamerFeedService provideBeamerFeedService(AppViewModel appViewModel, BeamerApiProvider beamerApiProvider) {
        return (IBeamerFeedService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideBeamerFeedService(appViewModel, beamerApiProvider));
    }
}
