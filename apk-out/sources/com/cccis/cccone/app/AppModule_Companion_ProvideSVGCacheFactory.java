package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideSVGCacheFactory implements Factory<SVGCache> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvideSVGCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SVGCache get() {
        return provideSVGCache(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvideSVGCacheFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvideSVGCacheFactory(provider);
    }

    public static SVGCache provideSVGCache(Context context) {
        return (SVGCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSVGCache(context));
    }
}
