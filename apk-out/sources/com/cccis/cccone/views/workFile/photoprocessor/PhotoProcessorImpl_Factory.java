package com.cccis.cccone.views.workFile.photoprocessor;

import android.content.Context;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PhotoProcessorImpl_Factory implements Factory<PhotoProcessorImpl> {
    private final Provider<AttachmentProcessor> attachmentProcessorProvider;
    private final Provider<Context> contextProvider;

    private PhotoProcessorImpl_Factory(Provider<Context> provider, Provider<AttachmentProcessor> provider2) {
        this.contextProvider = provider;
        this.attachmentProcessorProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PhotoProcessorImpl get() {
        return newInstance(this.contextProvider.get(), this.attachmentProcessorProvider.get());
    }

    public static PhotoProcessorImpl_Factory create(Provider<Context> provider, Provider<AttachmentProcessor> provider2) {
        return new PhotoProcessorImpl_Factory(provider, provider2);
    }

    public static PhotoProcessorImpl newInstance(Context context, AttachmentProcessor attachmentProcessor) {
        return new PhotoProcessorImpl(context, attachmentProcessor);
    }
}
