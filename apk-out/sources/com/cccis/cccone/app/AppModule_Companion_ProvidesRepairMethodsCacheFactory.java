package com.cccis.cccone.app;

import com.cccis.cccone.views.repairMethods.RepairMethodsCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvidesRepairMethodsCacheFactory implements Factory<RepairMethodsCache> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RepairMethodsCache get() {
        return providesRepairMethodsCache();
    }

    public static AppModule_Companion_ProvidesRepairMethodsCacheFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RepairMethodsCache providesRepairMethodsCache() {
        return (RepairMethodsCache) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providesRepairMethodsCache());
    }

    private static final class InstanceHolder {
        static final AppModule_Companion_ProvidesRepairMethodsCacheFactory INSTANCE = new AppModule_Companion_ProvidesRepairMethodsCacheFactory();

        private InstanceHolder() {
        }
    }
}
