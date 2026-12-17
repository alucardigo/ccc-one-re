package com.cccis.cccone.views.diagnostic.history;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticViewController_MembersInjector implements MembersInjector<DiagnosticViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<NetworkConnectivityService> connectivityServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DiagnosticsCache> diagnosticsCacheProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<ResourceResolver> resourcesProvider;
    private final Provider<ITimeFormatProvider> timeFormatProvider;

    private DiagnosticViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AppViewModel> provider8, Provider<ResourceResolver> provider9, Provider<BitmapProviderFactory> provider10, Provider<DiagnosticsCache> provider11, Provider<ITimeFormatProvider> provider12, Provider<NetworkConnectivityService> provider13) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.appViewModelProvider = provider8;
        this.resourcesProvider = provider9;
        this.bitmapProviderFactoryProvider = provider10;
        this.diagnosticsCacheProvider = provider11;
        this.timeFormatProvider = provider12;
        this.connectivityServiceProvider = provider13;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DiagnosticViewController diagnosticViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(diagnosticViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(diagnosticViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(diagnosticViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(diagnosticViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(diagnosticViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(diagnosticViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(diagnosticViewController, this.contextProvider.get());
        injectAppViewModel(diagnosticViewController, this.appViewModelProvider.get());
        injectResources(diagnosticViewController, this.resourcesProvider.get());
        injectBitmapProviderFactory(diagnosticViewController, this.bitmapProviderFactoryProvider.get());
        injectDiagnosticsCache(diagnosticViewController, this.diagnosticsCacheProvider.get());
        injectTimeFormatProvider(diagnosticViewController, this.timeFormatProvider.get());
        injectConnectivityService(diagnosticViewController, this.connectivityServiceProvider.get());
    }

    public static MembersInjector<DiagnosticViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AppViewModel> provider8, Provider<ResourceResolver> provider9, Provider<BitmapProviderFactory> provider10, Provider<DiagnosticsCache> provider11, Provider<ITimeFormatProvider> provider12, Provider<NetworkConnectivityService> provider13) {
        return new DiagnosticViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public static void injectAppViewModel(DiagnosticViewController diagnosticViewController, AppViewModel appViewModel) {
        diagnosticViewController.appViewModel = appViewModel;
    }

    public static void injectResources(DiagnosticViewController diagnosticViewController, ResourceResolver resourceResolver) {
        diagnosticViewController.resources = resourceResolver;
    }

    public static void injectBitmapProviderFactory(DiagnosticViewController diagnosticViewController, BitmapProviderFactory bitmapProviderFactory) {
        diagnosticViewController.bitmapProviderFactory = bitmapProviderFactory;
    }

    public static void injectDiagnosticsCache(DiagnosticViewController diagnosticViewController, DiagnosticsCache diagnosticsCache) {
        diagnosticViewController.diagnosticsCache = diagnosticsCache;
    }

    public static void injectTimeFormatProvider(DiagnosticViewController diagnosticViewController, ITimeFormatProvider iTimeFormatProvider) {
        diagnosticViewController.timeFormatProvider = iTimeFormatProvider;
    }

    public static void injectConnectivityService(DiagnosticViewController diagnosticViewController, NetworkConnectivityService networkConnectivityService) {
        diagnosticViewController.connectivityService = networkConnectivityService;
    }
}
