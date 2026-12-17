package com.cccis.cccone.services;

import com.cccis.cccone.app.net.interceptors.ApiHeadersInterceptor;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final class ServiceModule2_Companion_ProvideOkHttp3ClientFactory implements Factory<OkHttpClient> {
    private final Provider<ApiHeadersInterceptor> apiHeadersInterceptorProvider;
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;

    private ServiceModule2_Companion_ProvideOkHttp3ClientFactory(Provider<ApiHeadersInterceptor> provider, Provider<IEnvironmentSettingsService> provider2, Provider<NetworkConnectivityService> provider3) {
        this.apiHeadersInterceptorProvider = provider;
        this.environmentSettingsServiceProvider = provider2;
        this.networkConnectivityServiceProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideOkHttp3Client(this.apiHeadersInterceptorProvider.get(), this.environmentSettingsServiceProvider.get(), this.networkConnectivityServiceProvider.get());
    }

    public static ServiceModule2_Companion_ProvideOkHttp3ClientFactory create(Provider<ApiHeadersInterceptor> provider, Provider<IEnvironmentSettingsService> provider2, Provider<NetworkConnectivityService> provider3) {
        return new ServiceModule2_Companion_ProvideOkHttp3ClientFactory(provider, provider2, provider3);
    }

    public static OkHttpClient provideOkHttp3Client(ApiHeadersInterceptor apiHeadersInterceptor, IEnvironmentSettingsService iEnvironmentSettingsService, NetworkConnectivityService networkConnectivityService) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(ServiceModule2.INSTANCE.provideOkHttp3Client(apiHeadersInterceptor, iEnvironmentSettingsService, networkConnectivityService));
    }
}
