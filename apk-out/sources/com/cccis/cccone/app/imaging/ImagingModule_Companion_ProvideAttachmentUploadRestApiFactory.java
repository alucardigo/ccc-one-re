package com.cccis.cccone.app.imaging;

import com.cccis.cccone.services.attachment.AttachmentUploadRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ImagingModule_Companion_ProvideAttachmentUploadRestApiFactory implements Factory<AttachmentUploadRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private ImagingModule_Companion_ProvideAttachmentUploadRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AttachmentUploadRestApi get() {
        return provideAttachmentUploadRestApi(this.retrofitProvider.get());
    }

    public static ImagingModule_Companion_ProvideAttachmentUploadRestApiFactory create(Provider<Retrofit> provider) {
        return new ImagingModule_Companion_ProvideAttachmentUploadRestApiFactory(provider);
    }

    public static AttachmentUploadRestApi provideAttachmentUploadRestApi(Retrofit retrofit) {
        return (AttachmentUploadRestApi) Preconditions.checkNotNullFromProvides(ImagingModule.INSTANCE.provideAttachmentUploadRestApi(retrofit));
    }
}
