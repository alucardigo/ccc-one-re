package com.cccis.cccone.views.home.workerTasks;

import android.content.Context;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkerTasksViewController_MembersInjector implements MembersInjector<WorkerTasksViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IRFSharedPreferences> preferencesProvider;
    private final Provider<IBackgroundPushNotificationService> pushNotificationServiceProvider;
    private final Provider<WorkerTasksViewModel> workerTasksVMProvider;

    private WorkerTasksViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkerTasksViewModel> provider8, Provider<IRFSharedPreferences> provider9, Provider<IBackgroundPushNotificationService> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.workerTasksVMProvider = provider8;
        this.preferencesProvider = provider9;
        this.pushNotificationServiceProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkerTasksViewController workerTasksViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workerTasksViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workerTasksViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workerTasksViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workerTasksViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workerTasksViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workerTasksViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workerTasksViewController, this.contextProvider.get());
        injectWorkerTasksVM(workerTasksViewController, this.workerTasksVMProvider.get());
        injectPreferences(workerTasksViewController, this.preferencesProvider.get());
        injectPushNotificationService(workerTasksViewController, this.pushNotificationServiceProvider.get());
    }

    public static MembersInjector<WorkerTasksViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<WorkerTasksViewModel> provider8, Provider<IRFSharedPreferences> provider9, Provider<IBackgroundPushNotificationService> provider10) {
        return new WorkerTasksViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectWorkerTasksVM(WorkerTasksViewController workerTasksViewController, WorkerTasksViewModel workerTasksViewModel) {
        workerTasksViewController.workerTasksVM = workerTasksViewModel;
    }

    public static void injectPreferences(WorkerTasksViewController workerTasksViewController, IRFSharedPreferences iRFSharedPreferences) {
        workerTasksViewController.preferences = iRFSharedPreferences;
    }

    public static void injectPushNotificationService(WorkerTasksViewController workerTasksViewController, IBackgroundPushNotificationService iBackgroundPushNotificationService) {
        workerTasksViewController.pushNotificationService = iBackgroundPushNotificationService;
    }
}
