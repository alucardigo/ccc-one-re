package com.cccis.cccone.app;

import com.cccis.cccone.services.user_profile_service.UpdatePhotoRestApi;
import com.cccis.cccone.services.user_profile_service.UserProfileService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideUserProfileServiceFactory implements Factory<UserProfileService> {
    private final Provider<UpdatePhotoRestApi> updatePhotoRestApiProvider;

    private AuthenticatedAppModule_Companion_ProvideUserProfileServiceFactory(Provider<UpdatePhotoRestApi> provider) {
        this.updatePhotoRestApiProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UserProfileService get() {
        return provideUserProfileService(this.updatePhotoRestApiProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideUserProfileServiceFactory create(Provider<UpdatePhotoRestApi> provider) {
        return new AuthenticatedAppModule_Companion_ProvideUserProfileServiceFactory(provider);
    }

    public static UserProfileService provideUserProfileService(UpdatePhotoRestApi updatePhotoRestApi) {
        return (UserProfileService) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideUserProfileService(updatePhotoRestApi));
    }
}
