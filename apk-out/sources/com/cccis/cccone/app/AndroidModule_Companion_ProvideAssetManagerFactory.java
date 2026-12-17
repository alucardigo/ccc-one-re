package com.cccis.cccone.app;

import android.app.Application;
import android.content.res.AssetManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AndroidModule_Companion_ProvideAssetManagerFactory implements Factory<AssetManager> {
    private final Provider<Application> appProvider;

    private AndroidModule_Companion_ProvideAssetManagerFactory(Provider<Application> provider) {
        this.appProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AssetManager get() {
        return provideAssetManager(this.appProvider.get());
    }

    public static AndroidModule_Companion_ProvideAssetManagerFactory create(Provider<Application> provider) {
        return new AndroidModule_Companion_ProvideAssetManagerFactory(provider);
    }

    public static AssetManager provideAssetManager(Application application) {
        return (AssetManager) Preconditions.checkNotNullFromProvides(AndroidModule.INSTANCE.provideAssetManager(application));
    }
}
