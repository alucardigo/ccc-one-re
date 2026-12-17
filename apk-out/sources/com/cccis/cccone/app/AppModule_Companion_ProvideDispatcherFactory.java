package com.cccis.cccone.app;

import com.cccis.framework.core.android.async.Dispatcher;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideDispatcherFactory implements Factory<Dispatcher> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Dispatcher get() {
        return provideDispatcher();
    }

    public static AppModule_Companion_ProvideDispatcherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Dispatcher provideDispatcher() {
        return (Dispatcher) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDispatcher());
    }

    private static final class InstanceHolder {
        static final AppModule_Companion_ProvideDispatcherFactory INSTANCE = new AppModule_Companion_ProvideDispatcherFactory();

        private InstanceHolder() {
        }
    }
}
