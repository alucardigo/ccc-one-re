package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.WorkfileSearchService;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideMRUWorkfilesServiceFactory implements Factory<IMruWorkfilesService> {
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IAppViewModelProvider> providerProvider;
    private final Provider<WorkfileSearchService> workfileSearchServiceProvider;

    private AuthenticatedAppModule_Companion_ProvideMRUWorkfilesServiceFactory(Provider<Context> provider, Provider<Bus> provider2, Provider<IAppViewModelProvider> provider3, Provider<WorkfileSearchService> provider4) {
        this.contextProvider = provider;
        this.eventBusProvider = provider2;
        this.providerProvider = provider3;
        this.workfileSearchServiceProvider = provider4;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IMruWorkfilesService get() {
        return provideMRUWorkfilesService(this.contextProvider.get(), this.eventBusProvider.get(), this.providerProvider.get(), this.workfileSearchServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideMRUWorkfilesServiceFactory create(Provider<Context> provider, Provider<Bus> provider2, Provider<IAppViewModelProvider> provider3, Provider<WorkfileSearchService> provider4) {
        return new AuthenticatedAppModule_Companion_ProvideMRUWorkfilesServiceFactory(provider, provider2, provider3, provider4);
    }

    public static IMruWorkfilesService provideMRUWorkfilesService(Context context, Bus bus, IAppViewModelProvider iAppViewModelProvider, WorkfileSearchService workfileSearchService) {
        return (IMruWorkfilesService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideMRUWorkfilesService(context, bus, iAppViewModelProvider, workfileSearchService));
    }
}
