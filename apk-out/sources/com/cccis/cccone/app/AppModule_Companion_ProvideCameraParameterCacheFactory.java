package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.framework.camera.CameraParameterCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideCameraParameterCacheFactory implements Factory<CameraParameterCache> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvideCameraParameterCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CameraParameterCache get() {
        return provideCameraParameterCache(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvideCameraParameterCacheFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvideCameraParameterCacheFactory(provider);
    }

    public static CameraParameterCache provideCameraParameterCache(Context context) {
        return (CameraParameterCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCameraParameterCache(context));
    }
}
