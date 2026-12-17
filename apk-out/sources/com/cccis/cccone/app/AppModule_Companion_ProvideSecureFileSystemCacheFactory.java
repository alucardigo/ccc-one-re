package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideSecureFileSystemCacheFactory implements Factory<SecureFileSystemCache<?>> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvideSecureFileSystemCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SecureFileSystemCache<?> get() {
        return provideSecureFileSystemCache(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvideSecureFileSystemCacheFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvideSecureFileSystemCacheFactory(provider);
    }

    public static SecureFileSystemCache<?> provideSecureFileSystemCache(Context context) {
        return (SecureFileSystemCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSecureFileSystemCache(context));
    }
}
