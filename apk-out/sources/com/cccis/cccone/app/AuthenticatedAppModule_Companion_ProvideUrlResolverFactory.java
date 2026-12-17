package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideUrlResolverFactory implements Factory<AttachmentResourceResolver> {
    private final Provider<Context> contextProvider;
    private final Provider<IEnvironmentSettingsService> environmentSettingsServiceProvider;
    private final Provider<AttachmentService> serviceProvider;

    private AuthenticatedAppModule_Companion_ProvideUrlResolverFactory(Provider<IEnvironmentSettingsService> provider, Provider<AttachmentService> provider2, Provider<Context> provider3) {
        this.environmentSettingsServiceProvider = provider;
        this.serviceProvider = provider2;
        this.contextProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AttachmentResourceResolver get() {
        return provideUrlResolver(this.environmentSettingsServiceProvider.get(), this.serviceProvider.get(), this.contextProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideUrlResolverFactory create(Provider<IEnvironmentSettingsService> provider, Provider<AttachmentService> provider2, Provider<Context> provider3) {
        return new AuthenticatedAppModule_Companion_ProvideUrlResolverFactory(provider, provider2, provider3);
    }

    public static AttachmentResourceResolver provideUrlResolver(IEnvironmentSettingsService iEnvironmentSettingsService, AttachmentService attachmentService, Context context) {
        return (AttachmentResourceResolver) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideUrlResolver(iEnvironmentSettingsService, attachmentService, context));
    }
}
