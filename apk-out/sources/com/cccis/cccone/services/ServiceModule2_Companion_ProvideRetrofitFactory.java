package com.cccis.cccone.services;

import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ServiceModule2_Companion_ProvideRetrofitFactory implements Factory<Retrofit> {
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<Gson> gsonProvider;
    private final Provider<OkHttpClient> okHttpClientProvider;

    private ServiceModule2_Companion_ProvideRetrofitFactory(Provider<Gson> provider, Provider<IEnvironmentSettingsService> provider2, Provider<OkHttpClient> provider3) {
        this.gsonProvider = provider;
        this.environmentSettingsServiceProvider = provider2;
        this.okHttpClientProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Retrofit get() {
        return provideRetrofit(this.gsonProvider.get(), this.environmentSettingsServiceProvider.get(), this.okHttpClientProvider.get());
    }

    public static ServiceModule2_Companion_ProvideRetrofitFactory create(Provider<Gson> provider, Provider<IEnvironmentSettingsService> provider2, Provider<OkHttpClient> provider3) {
        return new ServiceModule2_Companion_ProvideRetrofitFactory(provider, provider2, provider3);
    }

    public static Retrofit provideRetrofit(Gson gson, IEnvironmentSettingsService iEnvironmentSettingsService, OkHttpClient okHttpClient) {
        return (Retrofit) Preconditions.checkNotNullFromProvides(ServiceModule2.INSTANCE.provideRetrofit(gson, iEnvironmentSettingsService, okHttpClient));
    }
}
