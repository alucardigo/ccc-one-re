package com.cccis.cccone.modules.authentication;

import com.cccis.cccone.services.authentication.AuthenticationRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticationModule_Companion_ProvideAuthenticationRestApiFactory implements Factory<AuthenticationRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticationModule_Companion_ProvideAuthenticationRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AuthenticationRestApi get() {
        return provideAuthenticationRestApi(this.retrofitProvider.get());
    }

    public static AuthenticationModule_Companion_ProvideAuthenticationRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticationModule_Companion_ProvideAuthenticationRestApiFactory(provider);
    }

    public static AuthenticationRestApi provideAuthenticationRestApi(Retrofit retrofit) {
        return (AuthenticationRestApi) Preconditions.checkNotNullFromProvides(AuthenticationModule.INSTANCE.provideAuthenticationRestApi(retrofit));
    }
}
