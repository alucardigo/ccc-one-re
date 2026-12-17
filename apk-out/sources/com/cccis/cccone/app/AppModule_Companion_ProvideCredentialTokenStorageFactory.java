package com.cccis.cccone.app;

import com.cccis.cccone.app.okta.CredentialTokenStorage;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideCredentialTokenStorageFactory implements Factory<CredentialTokenStorage> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;

    private AppModule_Companion_ProvideCredentialTokenStorageFactory(Provider<CoroutineDispatcher> provider) {
        this.ioDispatcherProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CredentialTokenStorage get() {
        return provideCredentialTokenStorage(this.ioDispatcherProvider.get());
    }

    public static AppModule_Companion_ProvideCredentialTokenStorageFactory create(Provider<CoroutineDispatcher> provider) {
        return new AppModule_Companion_ProvideCredentialTokenStorageFactory(provider);
    }

    public static CredentialTokenStorage provideCredentialTokenStorage(CoroutineDispatcher coroutineDispatcher) {
        return (CredentialTokenStorage) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCredentialTokenStorage(coroutineDispatcher));
    }
}
