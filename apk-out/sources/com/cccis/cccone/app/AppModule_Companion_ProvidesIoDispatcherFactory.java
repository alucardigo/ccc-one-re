package com.cccis.cccone.app;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvidesIoDispatcherFactory implements Factory<CoroutineDispatcher> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CoroutineDispatcher get() {
        return providesIoDispatcher();
    }

    public static AppModule_Companion_ProvidesIoDispatcherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CoroutineDispatcher providesIoDispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providesIoDispatcher());
    }

    private static final class InstanceHolder {
        static final AppModule_Companion_ProvidesIoDispatcherFactory INSTANCE = new AppModule_Companion_ProvidesIoDispatcherFactory();

        private InstanceHolder() {
        }
    }
}
