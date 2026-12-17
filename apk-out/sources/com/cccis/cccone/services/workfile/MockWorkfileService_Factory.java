package com.cccis.cccone.services.workfile;

import android.content.res.AssetManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MockWorkfileService_Factory implements Factory<MockWorkfileService> {
    private final Provider<AssetManager> assetManagerProvider;

    private MockWorkfileService_Factory(Provider<AssetManager> provider) {
        this.assetManagerProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MockWorkfileService get() {
        return newInstance(this.assetManagerProvider.get());
    }

    public static MockWorkfileService_Factory create(Provider<AssetManager> provider) {
        return new MockWorkfileService_Factory(provider);
    }

    public static MockWorkfileService newInstance(AssetManager assetManager) {
        return new MockWorkfileService(assetManager);
    }
}
