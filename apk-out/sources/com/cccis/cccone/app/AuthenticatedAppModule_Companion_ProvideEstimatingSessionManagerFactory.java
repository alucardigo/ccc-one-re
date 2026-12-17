package com.cccis.cccone.app;

import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideEstimatingSessionManagerFactory implements Factory<EstimatingSessionManager> {
    private final Provider<Bus> eventBusProvider;

    private AuthenticatedAppModule_Companion_ProvideEstimatingSessionManagerFactory(Provider<Bus> provider) {
        this.eventBusProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public EstimatingSessionManager get() {
        return provideEstimatingSessionManager(this.eventBusProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideEstimatingSessionManagerFactory create(Provider<Bus> provider) {
        return new AuthenticatedAppModule_Companion_ProvideEstimatingSessionManagerFactory(provider);
    }

    public static EstimatingSessionManager provideEstimatingSessionManager(Bus bus) {
        return (EstimatingSessionManager) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideEstimatingSessionManager(bus));
    }
}
