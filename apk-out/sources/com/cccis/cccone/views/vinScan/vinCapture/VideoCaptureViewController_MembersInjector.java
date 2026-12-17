package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.videoCapture.camera.CameraManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoCaptureViewController_MembersInjector implements MembersInjector<VideoCaptureViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<CameraManager> cameraManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<Bus> eventBusProvider2;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private VideoCaptureViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<CameraManager> provider8, Provider<Bus> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.cameraManagerProvider = provider8;
        this.eventBusProvider2 = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VideoCaptureViewController videoCaptureViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(videoCaptureViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(videoCaptureViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(videoCaptureViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(videoCaptureViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(videoCaptureViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(videoCaptureViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(videoCaptureViewController, this.contextProvider.get());
        injectCameraManager(videoCaptureViewController, this.cameraManagerProvider.get());
        injectEventBus(videoCaptureViewController, this.eventBusProvider2.get());
    }

    public static MembersInjector<VideoCaptureViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<CameraManager> provider8, Provider<Bus> provider9) {
        return new VideoCaptureViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectCameraManager(VideoCaptureViewController videoCaptureViewController, CameraManager cameraManager) {
        videoCaptureViewController.cameraManager = cameraManager;
    }

    public static void injectEventBus(VideoCaptureViewController videoCaptureViewController, Bus bus) {
        videoCaptureViewController.eventBus = bus;
    }
}
