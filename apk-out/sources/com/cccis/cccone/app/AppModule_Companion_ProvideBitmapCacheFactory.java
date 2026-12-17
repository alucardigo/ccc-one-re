package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.framework.core.common.caching.BitmapCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideBitmapCacheFactory implements Factory<BitmapCache> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvideBitmapCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BitmapCache get() {
        return provideBitmapCache(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvideBitmapCacheFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvideBitmapCacheFactory(provider);
    }

    public static BitmapCache provideBitmapCache(Context context) {
        return (BitmapCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideBitmapCache(context));
    }
}
