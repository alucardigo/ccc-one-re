package com.cccis.cccone.app;

import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideAppReviewServiceFactory implements Factory<IAppReviewService> {
    private final Provider<UserSettingsService> settingsServiceProvider;

    private AuthenticatedAppModule_Companion_ProvideAppReviewServiceFactory(Provider<UserSettingsService> provider) {
        this.settingsServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IAppReviewService get() {
        return provideAppReviewService(this.settingsServiceProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideAppReviewServiceFactory create(Provider<UserSettingsService> provider) {
        return new AuthenticatedAppModule_Companion_ProvideAppReviewServiceFactory(provider);
    }

    public static IAppReviewService provideAppReviewService(UserSettingsService userSettingsService) {
        return (IAppReviewService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideAppReviewService(userSettingsService));
    }
}
