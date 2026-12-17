package com.cccis.cccone.views;

import com.cccis.cccone.services.workfile.DiagnosticScanRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedActivityModule_Companion_ProvideDiagnosticScanRestApiFactory implements Factory<DiagnosticScanRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedActivityModule_Companion_ProvideDiagnosticScanRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DiagnosticScanRestApi get() {
        return provideDiagnosticScanRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedActivityModule_Companion_ProvideDiagnosticScanRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedActivityModule_Companion_ProvideDiagnosticScanRestApiFactory(provider);
    }

    public static DiagnosticScanRestApi provideDiagnosticScanRestApi(Retrofit retrofit) {
        return (DiagnosticScanRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedActivityModule.INSTANCE.provideDiagnosticScanRestApi(retrofit));
    }
}
