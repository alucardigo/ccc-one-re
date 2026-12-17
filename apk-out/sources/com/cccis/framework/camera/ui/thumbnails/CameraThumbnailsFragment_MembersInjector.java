package com.cccis.framework.camera.ui.thumbnails;

import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CameraThumbnailsFragment_MembersInjector implements MembersInjector<CameraThumbnailsFragment> {
    private final Provider<ImageLoader> imageLoaderProvider;
    private final Provider<AttachmentResourceResolver> resourceResolverProvider;

    private CameraThumbnailsFragment_MembersInjector(Provider<ImageLoader> provider, Provider<AttachmentResourceResolver> provider2) {
        this.imageLoaderProvider = provider;
        this.resourceResolverProvider = provider2;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CameraThumbnailsFragment cameraThumbnailsFragment) {
        injectImageLoader(cameraThumbnailsFragment, this.imageLoaderProvider.get());
        injectResourceResolver(cameraThumbnailsFragment, this.resourceResolverProvider.get());
    }

    public static MembersInjector<CameraThumbnailsFragment> create(Provider<ImageLoader> provider, Provider<AttachmentResourceResolver> provider2) {
        return new CameraThumbnailsFragment_MembersInjector(provider, provider2);
    }

    public static void injectImageLoader(CameraThumbnailsFragment cameraThumbnailsFragment, ImageLoader imageLoader) {
        cameraThumbnailsFragment.imageLoader = imageLoader;
    }

    public static void injectResourceResolver(CameraThumbnailsFragment cameraThumbnailsFragment, AttachmentResourceResolver attachmentResourceResolver) {
        cameraThumbnailsFragment.resourceResolver = attachmentResourceResolver;
    }
}
