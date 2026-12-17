package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideSecureBitmapCacheFactory implements Factory<SecureBitmapCache> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvideSecureBitmapCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SecureBitmapCache get() {
        return provideSecureBitmapCache(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvideSecureBitmapCacheFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvideSecureBitmapCacheFactory(provider);
    }

    public static SecureBitmapCache provideSecureBitmapCache(Context context) {
        return (SecureBitmapCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSecureBitmapCache(context));
    }
}
