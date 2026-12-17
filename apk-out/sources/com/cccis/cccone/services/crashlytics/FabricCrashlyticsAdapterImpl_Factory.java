package com.cccis.cccone.services.crashlytics;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class FabricCrashlyticsAdapterImpl_Factory implements Factory<FabricCrashlyticsAdapterImpl> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FabricCrashlyticsAdapterImpl get() {
        return newInstance();
    }

    public static FabricCrashlyticsAdapterImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FabricCrashlyticsAdapterImpl newInstance() {
        return new FabricCrashlyticsAdapterImpl();
    }

    private static final class InstanceHolder {
        static final FabricCrashlyticsAdapterImpl_Factory INSTANCE = new FabricCrashlyticsAdapterImpl_Factory();

        private InstanceHolder() {
        }
    }
}
