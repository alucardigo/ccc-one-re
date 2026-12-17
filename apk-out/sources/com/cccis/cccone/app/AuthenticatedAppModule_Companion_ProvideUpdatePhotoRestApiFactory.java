package com.cccis.cccone.app;

import com.cccis.cccone.services.user_profile_service.UpdatePhotoRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideUpdatePhotoRestApiFactory implements Factory<UpdatePhotoRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideUpdatePhotoRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UpdatePhotoRestApi get() {
        return provideUpdatePhotoRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideUpdatePhotoRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideUpdatePhotoRestApiFactory(provider);
    }

    public static UpdatePhotoRestApi provideUpdatePhotoRestApi(Retrofit retrofit) {
        return (UpdatePhotoRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideUpdatePhotoRestApi(retrofit));
    }
}
