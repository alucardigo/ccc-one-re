package com.cccis.cccone.app;

import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.services.beamer.IBeamerFeedService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideBeamerFeedViewModelFactory implements Factory<BeamerFeedViewModel> {
    private final Provider<IBeamerFeedService> beamerFeedServiceProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private AuthenticatedAppModule_Companion_ProvideBeamerFeedViewModelFactory(Provider<IBeamerFeedService> provider, Provider<UserSettingsService> provider2, Provider<NetworkConnectivityService> provider3) {
        this.beamerFeedServiceProvider = provider;
        this.userSettingsServiceProvider = provider2;
        this.networkConnectivityServiceProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BeamerFeedViewModel get() {
        return provideBeamerFeedViewModel(this.beamerFeedServiceProvider.get(), this.userSettingsServiceProvider.get(), this.networkConnectivityServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideBeamerFeedViewModelFactory create(Provider<IBeamerFeedService> provider, Provider<UserSettingsService> provider2, Provider<NetworkConnectivityService> provider3) {
        return new AuthenticatedAppModule_Companion_ProvideBeamerFeedViewModelFactory(provider, provider2, provider3);
    }

    public static BeamerFeedViewModel provideBeamerFeedViewModel(IBeamerFeedService iBeamerFeedService, UserSettingsService userSettingsService, NetworkConnectivityService networkConnectivityService) {
        return (BeamerFeedViewModel) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideBeamerFeedViewModel(iBeamerFeedService, userSettingsService, networkConnectivityService));
    }
}
