package com.cccis.cccone.views.workFile.photouploader;

import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PhotoUploaderImpl_Factory implements Factory<PhotoUploaderImpl> {
    private final Provider<IWorkfilePhotoManager> photoManagerProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;

    private PhotoUploaderImpl_Factory(Provider<IWorkfilePhotoManager> provider, Provider<IWorkfileBusinessLogic> provider2) {
        this.photoManagerProvider = provider;
        this.workfileBusinessLogicProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PhotoUploaderImpl get() {
        return newInstance(this.photoManagerProvider.get(), this.workfileBusinessLogicProvider.get());
    }

    public static PhotoUploaderImpl_Factory create(Provider<IWorkfilePhotoManager> provider, Provider<IWorkfileBusinessLogic> provider2) {
        return new PhotoUploaderImpl_Factory(provider, provider2);
    }

    public static PhotoUploaderImpl newInstance(IWorkfilePhotoManager iWorkfilePhotoManager, IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        return new PhotoUploaderImpl(iWorkfilePhotoManager, iWorkfileBusinessLogic);
    }
}
