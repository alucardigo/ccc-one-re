package com.cccis.cccone.app.imaging;

import com.cccis.cccone.services.attachment.AttachmentService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BitmapProviderFactoryImpl_Factory implements Factory<BitmapProviderFactoryImpl> {
    private final Provider<AttachmentService> attachmentServiceProvider;

    private BitmapProviderFactoryImpl_Factory(Provider<AttachmentService> provider) {
        this.attachmentServiceProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BitmapProviderFactoryImpl get() {
        return newInstance(this.attachmentServiceProvider.get());
    }

    public static BitmapProviderFactoryImpl_Factory create(Provider<AttachmentService> provider) {
        return new BitmapProviderFactoryImpl_Factory(provider);
    }

    public static BitmapProviderFactoryImpl newInstance(AttachmentService attachmentService) {
        return new BitmapProviderFactoryImpl(attachmentService);
    }
}
