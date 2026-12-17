package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileSearchListViewController_MembersInjector implements MembersInjector<WorkFileSearchListViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<WorkfilePerfTracer> workfilePerfTracerProvider;

    private WorkFileSearchListViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<WorkfilePerfTracer> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.bitmapProviderFactoryProvider = provider8;
        this.workfilePerfTracerProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkFileSearchListViewController workFileSearchListViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workFileSearchListViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workFileSearchListViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workFileSearchListViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workFileSearchListViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workFileSearchListViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workFileSearchListViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workFileSearchListViewController, this.contextProvider.get());
        injectBitmapProviderFactory(workFileSearchListViewController, this.bitmapProviderFactoryProvider.get());
        injectWorkfilePerfTracer(workFileSearchListViewController, this.workfilePerfTracerProvider.get());
    }

    public static MembersInjector<WorkFileSearchListViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<WorkfilePerfTracer> provider9) {
        return new WorkFileSearchListViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectBitmapProviderFactory(WorkFileSearchListViewController workFileSearchListViewController, BitmapProviderFactory bitmapProviderFactory) {
        workFileSearchListViewController.bitmapProviderFactory = bitmapProviderFactory;
    }

    public static void injectWorkfilePerfTracer(WorkFileSearchListViewController workFileSearchListViewController, WorkfilePerfTracer workfilePerfTracer) {
        workFileSearchListViewController.workfilePerfTracer = workfilePerfTracer;
    }
}
