package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel;

import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FastPhotoCaptureItemModel_MembersInjector implements MembersInjector<FastPhotoCaptureItemModel> {
    private final Provider<IAnalyticsService> analyticsProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;

    private FastPhotoCaptureItemModel_MembersInjector(Provider<AttachmentService> provider, Provider<IAnalyticsService> provider2) {
        this.attachmentServiceProvider = provider;
        this.analyticsProvider = provider2;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FastPhotoCaptureItemModel fastPhotoCaptureItemModel) {
        injectAttachmentService(fastPhotoCaptureItemModel, this.attachmentServiceProvider.get());
        injectAnalytics(fastPhotoCaptureItemModel, this.analyticsProvider.get());
    }

    public static MembersInjector<FastPhotoCaptureItemModel> create(Provider<AttachmentService> provider, Provider<IAnalyticsService> provider2) {
        return new FastPhotoCaptureItemModel_MembersInjector(provider, provider2);
    }

    public static void injectAttachmentService(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, AttachmentService attachmentService) {
        fastPhotoCaptureItemModel.attachmentService = attachmentService;
    }

    public static void injectAnalytics(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, IAnalyticsService iAnalyticsService) {
        fastPhotoCaptureItemModel.analytics = iAnalyticsService;
    }
}
