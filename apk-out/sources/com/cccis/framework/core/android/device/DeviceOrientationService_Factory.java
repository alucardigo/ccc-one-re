package com.cccis.framework.core.android.device;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DeviceOrientationService_Factory implements Factory<DeviceOrientationService> {
    private final Provider<Context> contextProvider;

    private DeviceOrientationService_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DeviceOrientationService get() {
        return newInstance(this.contextProvider.get());
    }

    public static DeviceOrientationService_Factory create(Provider<Context> provider) {
        return new DeviceOrientationService_Factory(provider);
    }

    public static DeviceOrientationService newInstance(Context context) {
        return new DeviceOrientationService(context);
    }
}
