package com.cccis.cccone.services;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class ServiceModule_Companion_ProvideGsonFactory implements Factory<Gson> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Gson get() {
        return provideGson();
    }

    public static ServiceModule_Companion_ProvideGsonFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Gson provideGson() {
        return (Gson) Preconditions.checkNotNullFromProvides(ServiceModule.INSTANCE.provideGson());
    }

    private static final class InstanceHolder {
        static final ServiceModule_Companion_ProvideGsonFactory INSTANCE = new ServiceModule_Companion_ProvideGsonFactory();

        private InstanceHolder() {
        }
    }
}
