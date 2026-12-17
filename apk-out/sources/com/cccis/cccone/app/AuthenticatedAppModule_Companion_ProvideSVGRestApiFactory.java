package com.cccis.cccone.app;

import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideSVGRestApiFactory implements Factory<SVGRestApi> {
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;

    private AuthenticatedAppModule_Companion_ProvideSVGRestApiFactory(Provider<IEnvironmentSettingsService> provider, Provider<NetworkConnectivityService> provider2) {
        this.environmentSettingsServiceProvider = provider;
        this.networkConnectivityServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SVGRestApi get() {
        return provideSVGRestApi(this.environmentSettingsServiceProvider.get(), this.networkConnectivityServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideSVGRestApiFactory create(Provider<IEnvironmentSettingsService> provider, Provider<NetworkConnectivityService> provider2) {
        return new AuthenticatedAppModule_Companion_ProvideSVGRestApiFactory(provider, provider2);
    }

    public static SVGRestApi provideSVGRestApi(IEnvironmentSettingsService iEnvironmentSettingsService, NetworkConnectivityService networkConnectivityService) {
        return (SVGRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideSVGRestApi(iEnvironmentSettingsService, networkConnectivityService));
    }
}
