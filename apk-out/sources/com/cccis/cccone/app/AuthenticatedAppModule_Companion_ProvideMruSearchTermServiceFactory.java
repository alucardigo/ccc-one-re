package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideMruSearchTermServiceFactory implements Factory<IMruSearchTermService> {
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IAppViewModelProvider> providerProvider;

    private AuthenticatedAppModule_Companion_ProvideMruSearchTermServiceFactory(Provider<Context> provider, Provider<IAppViewModelProvider> provider2, Provider<Bus> provider3) {
        this.contextProvider = provider;
        this.providerProvider = provider2;
        this.eventBusProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IMruSearchTermService get() {
        return provideMruSearchTermService(this.contextProvider.get(), this.providerProvider.get(), this.eventBusProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideMruSearchTermServiceFactory create(Provider<Context> provider, Provider<IAppViewModelProvider> provider2, Provider<Bus> provider3) {
        return new AuthenticatedAppModule_Companion_ProvideMruSearchTermServiceFactory(provider, provider2, provider3);
    }

    public static IMruSearchTermService provideMruSearchTermService(Context context, IAppViewModelProvider iAppViewModelProvider, Bus bus) {
        return (IMruSearchTermService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideMruSearchTermService(context, iAppViewModelProvider, bus));
    }
}
