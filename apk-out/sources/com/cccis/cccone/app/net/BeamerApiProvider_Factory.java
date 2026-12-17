package com.cccis.cccone.app.net;

import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BeamerApiProvider_Factory implements Factory<BeamerApiProvider> {
    private final Provider<Gson> gsonProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;

    private BeamerApiProvider_Factory(Provider<NetworkConnectivityService> provider, Provider<Gson> provider2) {
        this.networkConnectivityServiceProvider = provider;
        this.gsonProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BeamerApiProvider get() {
        return newInstance(this.networkConnectivityServiceProvider.get(), this.gsonProvider.get());
    }

    public static BeamerApiProvider_Factory create(Provider<NetworkConnectivityService> provider, Provider<Gson> provider2) {
        return new BeamerApiProvider_Factory(provider, provider2);
    }

    public static BeamerApiProvider newInstance(NetworkConnectivityService networkConnectivityService, Gson gson) {
        return new BeamerApiProvider(networkConnectivityService, gson);
    }
}
