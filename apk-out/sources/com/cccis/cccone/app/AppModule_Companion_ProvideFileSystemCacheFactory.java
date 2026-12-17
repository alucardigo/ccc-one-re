package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.framework.core.common.caching.FileSystemCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideFileSystemCacheFactory implements Factory<FileSystemCache<?>> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvideFileSystemCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FileSystemCache<?> get() {
        return provideFileSystemCache(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvideFileSystemCacheFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvideFileSystemCacheFactory(provider);
    }

    public static FileSystemCache<?> provideFileSystemCache(Context context) {
        return (FileSystemCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideFileSystemCache(context));
    }
}
