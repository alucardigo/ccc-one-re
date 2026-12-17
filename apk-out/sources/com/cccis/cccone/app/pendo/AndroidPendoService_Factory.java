package com.cccis.cccone.app.pendo;

import android.app.Application;
import com.cccis.cccone.app.IAppViewModelProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AndroidPendoService_Factory implements Factory<AndroidPendoService> {
    private final Provider<Application> appProvider;
    private final Provider<IAppViewModelProvider> appViewModelProvider;

    private AndroidPendoService_Factory(Provider<Application> provider, Provider<IAppViewModelProvider> provider2) {
        this.appProvider = provider;
        this.appViewModelProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AndroidPendoService get() {
        return newInstance(this.appProvider.get(), this.appViewModelProvider.get());
    }

    public static AndroidPendoService_Factory create(Provider<Application> provider, Provider<IAppViewModelProvider> provider2) {
        return new AndroidPendoService_Factory(provider, provider2);
    }

    public static AndroidPendoService newInstance(Application application, IAppViewModelProvider iAppViewModelProvider) {
        return new AndroidPendoService(application, iAppViewModelProvider);
    }
}
