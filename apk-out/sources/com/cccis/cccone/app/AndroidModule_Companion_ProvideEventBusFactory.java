package com.cccis.cccone.app;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class AndroidModule_Companion_ProvideEventBusFactory implements Factory<Bus> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Bus get() {
        return provideEventBus();
    }

    public static AndroidModule_Companion_ProvideEventBusFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Bus provideEventBus() {
        return (Bus) Preconditions.checkNotNullFromProvides(AndroidModule.INSTANCE.provideEventBus());
    }

    private static final class InstanceHolder {
        static final AndroidModule_Companion_ProvideEventBusFactory INSTANCE = new AndroidModule_Companion_ProvideEventBusFactory();

        private InstanceHolder() {
        }
    }
}
