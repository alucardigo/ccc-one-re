package com.cccis.cccone.services;

import com.cccis.cccone.app.net.interceptors.SSOApiHeadersInterceptor;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final class SSOServiceModule_Companion_ProvideOkHttp3ClientForSSOFactory implements Factory<OkHttpClient> {
    private final Provider<SSOApiHeadersInterceptor> apiHeadersInterceptorProvider;
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;

    private SSOServiceModule_Companion_ProvideOkHttp3ClientForSSOFactory(Provider<SSOApiHeadersInterceptor> provider, Provider<NetworkConnectivityService> provider2, Provider<IEnvironmentSettingsService> provider3) {
        this.apiHeadersInterceptorProvider = provider;
        this.networkConnectivityServiceProvider = provider2;
        this.environmentSettingsServiceProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideOkHttp3ClientForSSO(this.apiHeadersInterceptorProvider.get(), this.networkConnectivityServiceProvider.get(), this.environmentSettingsServiceProvider.get());
    }

    public static SSOServiceModule_Companion_ProvideOkHttp3ClientForSSOFactory create(Provider<SSOApiHeadersInterceptor> provider, Provider<NetworkConnectivityService> provider2, Provider<IEnvironmentSettingsService> provider3) {
        return new SSOServiceModule_Companion_ProvideOkHttp3ClientForSSOFactory(provider, provider2, provider3);
    }

    public static OkHttpClient provideOkHttp3ClientForSSO(SSOApiHeadersInterceptor sSOApiHeadersInterceptor, NetworkConnectivityService networkConnectivityService, IEnvironmentSettingsService iEnvironmentSettingsService) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(SSOServiceModule.INSTANCE.provideOkHttp3ClientForSSO(sSOApiHeadersInterceptor, networkConnectivityService, iEnvironmentSettingsService));
    }
}
