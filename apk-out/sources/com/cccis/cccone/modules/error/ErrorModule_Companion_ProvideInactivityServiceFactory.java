package com.cccis.cccone.modules.error;

import com.cccis.framework.ui.services.ApplicationInactivityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class ErrorModule_Companion_ProvideInactivityServiceFactory implements Factory<ApplicationInactivityService> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ApplicationInactivityService get() {
        return provideInactivityService();
    }

    public static ErrorModule_Companion_ProvideInactivityServiceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ApplicationInactivityService provideInactivityService() {
        return (ApplicationInactivityService) Preconditions.checkNotNullFromProvides(ErrorModule.INSTANCE.provideInactivityService());
    }

    private static final class InstanceHolder {
        static final ErrorModule_Companion_ProvideInactivityServiceFactory INSTANCE = new ErrorModule_Companion_ProvideInactivityServiceFactory();

        private InstanceHolder() {
        }
    }
}
