package com.cccis.cccone.views.workFile;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileLoadingViewController_MembersInjector implements MembersInjector<WorkfileLoadingViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IWorkfileLauncher> workfileLauncherProvider;
    private final Provider<IWorkfileService> workfileServiceProvider;

    private WorkfileLoadingViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<IWorkfileService> provider9, Provider<IWorkfileLauncher> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.bitmapProviderFactoryProvider = provider8;
        this.workfileServiceProvider = provider9;
        this.workfileLauncherProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileLoadingViewController workfileLoadingViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileLoadingViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileLoadingViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileLoadingViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileLoadingViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileLoadingViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileLoadingViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileLoadingViewController, this.contextProvider.get());
        injectBitmapProviderFactory(workfileLoadingViewController, this.bitmapProviderFactoryProvider.get());
        injectWorkfileService(workfileLoadingViewController, this.workfileServiceProvider.get());
        injectWorkfileLauncher(workfileLoadingViewController, this.workfileLauncherProvider.get());
    }

    public static MembersInjector<WorkfileLoadingViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<IWorkfileService> provider9, Provider<IWorkfileLauncher> provider10) {
        return new WorkfileLoadingViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectBitmapProviderFactory(WorkfileLoadingViewController workfileLoadingViewController, BitmapProviderFactory bitmapProviderFactory) {
        workfileLoadingViewController.bitmapProviderFactory = bitmapProviderFactory;
    }

    public static void injectWorkfileService(WorkfileLoadingViewController workfileLoadingViewController, IWorkfileService iWorkfileService) {
        workfileLoadingViewController.workfileService = iWorkfileService;
    }

    public static void injectWorkfileLauncher(WorkfileLoadingViewController workfileLoadingViewController, IWorkfileLauncher iWorkfileLauncher) {
        workfileLoadingViewController.workfileLauncher = iWorkfileLauncher;
    }
}
