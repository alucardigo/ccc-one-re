package com.cccis.cccone.views.workFile.menu.addPhoto;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class MenuPhotoCaptureViewController_MembersInjector implements MembersInjector<MenuPhotoCaptureViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IPhotoCaptureControllerFactory> photoCaptureControllerFactoryProvider;

    private MenuPhotoCaptureViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NetworkConnectivityService> provider8, Provider<IPhotoCaptureControllerFactory> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.networkServiceProvider = provider8;
        this.photoCaptureControllerFactoryProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MenuPhotoCaptureViewController menuPhotoCaptureViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(menuPhotoCaptureViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(menuPhotoCaptureViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(menuPhotoCaptureViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(menuPhotoCaptureViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(menuPhotoCaptureViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(menuPhotoCaptureViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(menuPhotoCaptureViewController, this.contextProvider.get());
        injectNetworkService(menuPhotoCaptureViewController, this.networkServiceProvider.get());
        injectPhotoCaptureControllerFactory(menuPhotoCaptureViewController, this.photoCaptureControllerFactoryProvider.get());
    }

    public static MembersInjector<MenuPhotoCaptureViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<NetworkConnectivityService> provider8, Provider<IPhotoCaptureControllerFactory> provider9) {
        return new MenuPhotoCaptureViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectNetworkService(MenuPhotoCaptureViewController menuPhotoCaptureViewController, NetworkConnectivityService networkConnectivityService) {
        menuPhotoCaptureViewController.networkService = networkConnectivityService;
    }

    public static void injectPhotoCaptureControllerFactory(MenuPhotoCaptureViewController menuPhotoCaptureViewController, IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory) {
        menuPhotoCaptureViewController.photoCaptureControllerFactory = iPhotoCaptureControllerFactory;
    }
}
