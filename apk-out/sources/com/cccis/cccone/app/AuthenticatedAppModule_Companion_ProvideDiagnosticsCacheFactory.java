package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.views.diagnostic.history.DiagnosticsCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideDiagnosticsCacheFactory implements Factory<DiagnosticsCache> {
    private final Provider<Context> contextProvider;

    private AuthenticatedAppModule_Companion_ProvideDiagnosticsCacheFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DiagnosticsCache get() {
        return provideDiagnosticsCache(this.contextProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideDiagnosticsCacheFactory create(Provider<Context> provider) {
        return new AuthenticatedAppModule_Companion_ProvideDiagnosticsCacheFactory(provider);
    }

    public static DiagnosticsCache provideDiagnosticsCache(Context context) {
        return (DiagnosticsCache) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideDiagnosticsCache(context));
    }
}
