package com.cccis.cccone.app.camera;

import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraFactory_Factory implements Factory<CameraFactory> {
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;

    private CameraFactory_Factory(Provider<IClientFeatureService> provider) {
        this.clientFeatureServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CameraFactory get() {
        return newInstance(this.clientFeatureServiceProvider.get());
    }

    public static CameraFactory_Factory create(Provider<IClientFeatureService> provider) {
        return new CameraFactory_Factory(provider);
    }

    public static CameraFactory newInstance(IClientFeatureService iClientFeatureService) {
        return new CameraFactory(iClientFeatureService);
    }
}
