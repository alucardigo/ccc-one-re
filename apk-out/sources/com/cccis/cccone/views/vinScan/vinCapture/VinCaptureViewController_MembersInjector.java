package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class VinCaptureViewController_MembersInjector implements MembersInjector<VinCaptureViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<ManualVinViewModel> manualVinViewModelProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<VinScannerViewModel> vinScannerViewModelProvider;

    private VinCaptureViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<VinScannerViewModel> provider8, Provider<ManualVinViewModel> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.vinScannerViewModelProvider = provider8;
        this.manualVinViewModelProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VinCaptureViewController vinCaptureViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(vinCaptureViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(vinCaptureViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(vinCaptureViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(vinCaptureViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(vinCaptureViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(vinCaptureViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(vinCaptureViewController, this.contextProvider.get());
        injectVinScannerViewModel(vinCaptureViewController, this.vinScannerViewModelProvider.get());
        injectManualVinViewModel(vinCaptureViewController, this.manualVinViewModelProvider.get());
    }

    public static MembersInjector<VinCaptureViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<VinScannerViewModel> provider8, Provider<ManualVinViewModel> provider9) {
        return new VinCaptureViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectVinScannerViewModel(VinCaptureViewController vinCaptureViewController, VinScannerViewModel vinScannerViewModel) {
        vinCaptureViewController.vinScannerViewModel = vinScannerViewModel;
    }

    public static void injectManualVinViewModel(VinCaptureViewController vinCaptureViewController, ManualVinViewModel manualVinViewModel) {
        vinCaptureViewController.manualVinViewModel = manualVinViewModel;
    }
}
