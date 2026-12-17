package com.cccis.cccone.views.workFile.areas.tasksTab;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileTasksTabViewController_MembersInjector implements MembersInjector<WorkfileTasksTabViewController> {
    private final Provider<IAnalyticsService> analyticsProvider;
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<ResourceResolver> resolverProvider;
    private final Provider<ITasksService> tasksServiceProvider;

    private WorkfileTasksTabViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IAnalyticsService> provider8, Provider<ResourceResolver> provider9, Provider<AppViewModel> provider10, Provider<ITasksService> provider11) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.analyticsProvider = provider8;
        this.resolverProvider = provider9;
        this.appViewModelProvider = provider10;
        this.tasksServiceProvider = provider11;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileTasksTabViewController workfileTasksTabViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileTasksTabViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileTasksTabViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileTasksTabViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileTasksTabViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileTasksTabViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileTasksTabViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileTasksTabViewController, this.contextProvider.get());
        injectAnalytics(workfileTasksTabViewController, this.analyticsProvider.get());
        injectResolver(workfileTasksTabViewController, this.resolverProvider.get());
        injectAppViewModel(workfileTasksTabViewController, this.appViewModelProvider.get());
        injectTasksService(workfileTasksTabViewController, this.tasksServiceProvider.get());
    }

    public static MembersInjector<WorkfileTasksTabViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IAnalyticsService> provider8, Provider<ResourceResolver> provider9, Provider<AppViewModel> provider10, Provider<ITasksService> provider11) {
        return new WorkfileTasksTabViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAnalytics(WorkfileTasksTabViewController workfileTasksTabViewController, IAnalyticsService iAnalyticsService) {
        workfileTasksTabViewController.analytics = iAnalyticsService;
    }

    public static void injectResolver(WorkfileTasksTabViewController workfileTasksTabViewController, ResourceResolver resourceResolver) {
        workfileTasksTabViewController.resolver = resourceResolver;
    }

    public static void injectAppViewModel(WorkfileTasksTabViewController workfileTasksTabViewController, AppViewModel appViewModel) {
        workfileTasksTabViewController.appViewModel = appViewModel;
    }

    public static void injectTasksService(WorkfileTasksTabViewController workfileTasksTabViewController, ITasksService iTasksService) {
        workfileTasksTabViewController.tasksService = iTasksService;
    }
}
