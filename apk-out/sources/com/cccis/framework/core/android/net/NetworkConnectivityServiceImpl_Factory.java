package com.cccis.framework.core.android.net;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class NetworkConnectivityServiceImpl_Factory implements Factory<NetworkConnectivityServiceImpl> {
    private final Provider<Context> contextProvider;

    private NetworkConnectivityServiceImpl_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NetworkConnectivityServiceImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static NetworkConnectivityServiceImpl_Factory create(Provider<Context> provider) {
        return new NetworkConnectivityServiceImpl_Factory(provider);
    }

    public static NetworkConnectivityServiceImpl newInstance(Context context) {
        return new NetworkConnectivityServiceImpl(context);
    }
}
