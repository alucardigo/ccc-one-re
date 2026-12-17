package com.cccis.cccone.app;

import android.app.Application;
import com.cccis.framework.core.android.tools.ResourceResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideResourceResolverFactory implements Factory<ResourceResolver> {
    private final Provider<Application> appProvider;

    private AuthenticatedAppModule_Companion_ProvideResourceResolverFactory(Provider<Application> provider) {
        this.appProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ResourceResolver get() {
        return provideResourceResolver(this.appProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideResourceResolverFactory create(Provider<Application> provider) {
        return new AuthenticatedAppModule_Companion_ProvideResourceResolverFactory(provider);
    }

    public static ResourceResolver provideResourceResolver(Application application) {
        return (ResourceResolver) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideResourceResolver(application));
    }
}
