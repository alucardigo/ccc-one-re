package com.cccis.cccone.app;

import android.app.Application;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideWorkfileRepositoryFactory implements Factory<IWorkfileRepository> {
    private final Provider<Application> appProvider;

    private AuthenticatedAppModule_Companion_ProvideWorkfileRepositoryFactory(Provider<Application> provider) {
        this.appProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IWorkfileRepository get() {
        return provideWorkfileRepository(this.appProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideWorkfileRepositoryFactory create(Provider<Application> provider) {
        return new AuthenticatedAppModule_Companion_ProvideWorkfileRepositoryFactory(provider);
    }

    public static IWorkfileRepository provideWorkfileRepository(Application application) {
        return (IWorkfileRepository) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideWorkfileRepository(application));
    }
}
