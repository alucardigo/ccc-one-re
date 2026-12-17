package com.cccis.cccone.modules.error;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ErrorModule_Companion_ProvideErrorReportingRestApiFactory implements Factory<ErrorReportingRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private ErrorModule_Companion_ProvideErrorReportingRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ErrorReportingRestApi get() {
        return provideErrorReportingRestApi(this.retrofitProvider.get());
    }

    public static ErrorModule_Companion_ProvideErrorReportingRestApiFactory create(Provider<Retrofit> provider) {
        return new ErrorModule_Companion_ProvideErrorReportingRestApiFactory(provider);
    }

    public static ErrorReportingRestApi provideErrorReportingRestApi(Retrofit retrofit) {
        return (ErrorReportingRestApi) Preconditions.checkNotNullFromProvides(ErrorModule.INSTANCE.provideErrorReportingRestApi(retrofit));
    }
}
