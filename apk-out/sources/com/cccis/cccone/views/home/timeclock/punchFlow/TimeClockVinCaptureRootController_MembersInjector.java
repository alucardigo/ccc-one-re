package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TimeClockVinCaptureRootController_MembersInjector implements MembersInjector<TimeClockVinCaptureRootController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<IDeviceOrientationService> deviceOrientationServiceProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IVibrateBeepManager> hapticFeedbackProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<VinScannerViewModel> vinScannerViewModelProvider;

    private TimeClockVinCaptureRootController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<VinScannerViewModel> provider8, Provider<IDeviceOrientationService> provider9, Provider<IVibrateBeepManager> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.vinScannerViewModelProvider = provider8;
        this.deviceOrientationServiceProvider = provider9;
        this.hapticFeedbackProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(TimeClockVinCaptureRootController timeClockVinCaptureRootController) {
        ActivityViewController_MembersInjector.injectPermissionManager(timeClockVinCaptureRootController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(timeClockVinCaptureRootController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(timeClockVinCaptureRootController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(timeClockVinCaptureRootController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(timeClockVinCaptureRootController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(timeClockVinCaptureRootController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(timeClockVinCaptureRootController, this.contextProvider.get());
        injectVinScannerViewModel(timeClockVinCaptureRootController, this.vinScannerViewModelProvider.get());
        injectDeviceOrientationService(timeClockVinCaptureRootController, this.deviceOrientationServiceProvider.get());
        injectHapticFeedback(timeClockVinCaptureRootController, this.hapticFeedbackProvider.get());
    }

    public static MembersInjector<TimeClockVinCaptureRootController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<VinScannerViewModel> provider8, Provider<IDeviceOrientationService> provider9, Provider<IVibrateBeepManager> provider10) {
        return new TimeClockVinCaptureRootController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectVinScannerViewModel(TimeClockVinCaptureRootController timeClockVinCaptureRootController, VinScannerViewModel vinScannerViewModel) {
        timeClockVinCaptureRootController.vinScannerViewModel = vinScannerViewModel;
    }

    public static void injectDeviceOrientationService(TimeClockVinCaptureRootController timeClockVinCaptureRootController, IDeviceOrientationService iDeviceOrientationService) {
        timeClockVinCaptureRootController.deviceOrientationService = iDeviceOrientationService;
    }

    public static void injectHapticFeedback(TimeClockVinCaptureRootController timeClockVinCaptureRootController, IVibrateBeepManager iVibrateBeepManager) {
        timeClockVinCaptureRootController.hapticFeedback = iVibrateBeepManager;
    }
}
