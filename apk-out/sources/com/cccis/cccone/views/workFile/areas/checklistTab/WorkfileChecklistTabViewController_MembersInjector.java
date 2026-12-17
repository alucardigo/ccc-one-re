package com.cccis.cccone.views.workFile.areas.checklistTab;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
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
public final class WorkfileChecklistTabViewController_MembersInjector implements MembersInjector<WorkfileChecklistTabViewController> {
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
    private final Provider<UserSettingsService> userSettingsServiceProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private WorkfileChecklistTabViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AppViewModel> provider8, Provider<UserSettingsService> provider9, Provider<ITasksService> provider10, Provider<ResourceResolver> provider11, Provider<IWorkfileRepository> provider12) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.appViewModelProvider = provider8;
        this.userSettingsServiceProvider = provider9;
        this.tasksServiceProvider = provider10;
        this.resolverProvider = provider11;
        this.workfileRepositoryProvider = provider12;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileChecklistTabViewController workfileChecklistTabViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileChecklistTabViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileChecklistTabViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileChecklistTabViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileChecklistTabViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileChecklistTabViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileChecklistTabViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileChecklistTabViewController, this.contextProvider.get());
        injectAppViewModel(workfileChecklistTabViewController, this.appViewModelProvider.get());
        injectUserSettingsService(workfileChecklistTabViewController, this.userSettingsServiceProvider.get());
        injectTasksService(workfileChecklistTabViewController, this.tasksServiceProvider.get());
        injectResolver(workfileChecklistTabViewController, this.resolverProvider.get());
        injectWorkfileRepository(workfileChecklistTabViewController, this.workfileRepositoryProvider.get());
    }

    public static MembersInjector<WorkfileChecklistTabViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AppViewModel> provider8, Provider<UserSettingsService> provider9, Provider<ITasksService> provider10, Provider<ResourceResolver> provider11, Provider<IWorkfileRepository> provider12) {
        return new WorkfileChecklistTabViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAppViewModel(WorkfileChecklistTabViewController workfileChecklistTabViewController, AppViewModel appViewModel) {
        workfileChecklistTabViewController.appViewModel = appViewModel;
    }

    public static void injectUserSettingsService(WorkfileChecklistTabViewController workfileChecklistTabViewController, UserSettingsService userSettingsService) {
        workfileChecklistTabViewController.userSettingsService = userSettingsService;
    }

    public static void injectTasksService(WorkfileChecklistTabViewController workfileChecklistTabViewController, ITasksService iTasksService) {
        workfileChecklistTabViewController.tasksService = iTasksService;
    }

    public static void injectResolver(WorkfileChecklistTabViewController workfileChecklistTabViewController, ResourceResolver resourceResolver) {
        workfileChecklistTabViewController.resolver = resourceResolver;
    }

    public static void injectWorkfileRepository(WorkfileChecklistTabViewController workfileChecklistTabViewController, IWorkfileRepository iWorkfileRepository) {
        workfileChecklistTabViewController.workfileRepository = iWorkfileRepository;
    }
}
