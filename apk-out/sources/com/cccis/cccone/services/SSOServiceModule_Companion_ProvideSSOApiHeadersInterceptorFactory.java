package com.cccis.cccone.services;

import com.cccis.cccone.app.net.interceptors.SSOApiHeadersInterceptor;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SSOServiceModule_Companion_ProvideSSOApiHeadersInterceptorFactory implements Factory<SSOApiHeadersInterceptor> {
    private final Provider<Bus> eventBusProvider;

    private SSOServiceModule_Companion_ProvideSSOApiHeadersInterceptorFactory(Provider<Bus> provider) {
        this.eventBusProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SSOApiHeadersInterceptor get() {
        return provideSSOApiHeadersInterceptor(this.eventBusProvider.get());
    }

    public static SSOServiceModule_Companion_ProvideSSOApiHeadersInterceptorFactory create(Provider<Bus> provider) {
        return new SSOServiceModule_Companion_ProvideSSOApiHeadersInterceptorFactory(provider);
    }

    public static SSOApiHeadersInterceptor provideSSOApiHeadersInterceptor(Bus bus) {
        return (SSOApiHeadersInterceptor) Preconditions.checkNotNullFromProvides(SSOServiceModule.INSTANCE.provideSSOApiHeadersInterceptor(bus));
    }
}
