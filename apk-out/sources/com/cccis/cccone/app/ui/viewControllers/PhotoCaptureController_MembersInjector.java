package com.cccis.cccone.app.ui.viewControllers;

import android.content.Context;
import com.cccis.cccone.app.camera.CameraFactory;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.workFile.photoCapture.API.IAttachmentProcessor;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PhotoCaptureController_MembersInjector implements MembersInjector<PhotoCaptureController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<IAttachmentProcessor> attachmentProcessorProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<CameraFactory> cameraFactoryProvider;
    private final Provider<CameraParameterCache> cameraParamCacheProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private PhotoCaptureController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IAttachmentProcessor> provider8, Provider<AttachmentService> provider9, Provider<CameraFactory> provider10, Provider<CameraParameterCache> provider11) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.attachmentProcessorProvider = provider8;
        this.attachmentServiceProvider = provider9;
        this.cameraFactoryProvider = provider10;
        this.cameraParamCacheProvider = provider11;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PhotoCaptureController photoCaptureController) {
        ActivityViewController_MembersInjector.injectPermissionManager(photoCaptureController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(photoCaptureController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(photoCaptureController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(photoCaptureController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(photoCaptureController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(photoCaptureController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(photoCaptureController, this.contextProvider.get());
        injectAttachmentProcessor(photoCaptureController, this.attachmentProcessorProvider.get());
        injectAttachmentService(photoCaptureController, this.attachmentServiceProvider.get());
        injectCameraFactory(photoCaptureController, this.cameraFactoryProvider.get());
        injectCameraParamCache(photoCaptureController, this.cameraParamCacheProvider.get());
    }

    public static MembersInjector<PhotoCaptureController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IAttachmentProcessor> provider8, Provider<AttachmentService> provider9, Provider<CameraFactory> provider10, Provider<CameraParameterCache> provider11) {
        return new PhotoCaptureController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAttachmentProcessor(PhotoCaptureController photoCaptureController, IAttachmentProcessor iAttachmentProcessor) {
        photoCaptureController.attachmentProcessor = iAttachmentProcessor;
    }

    public static void injectAttachmentService(PhotoCaptureController photoCaptureController, AttachmentService attachmentService) {
        photoCaptureController.attachmentService = attachmentService;
    }

    public static void injectCameraFactory(PhotoCaptureController photoCaptureController, CameraFactory cameraFactory) {
        photoCaptureController.cameraFactory = cameraFactory;
    }

    public static void injectCameraParamCache(PhotoCaptureController photoCaptureController, CameraParameterCache cameraParameterCache) {
        photoCaptureController.cameraParamCache = cameraParameterCache;
    }
}
