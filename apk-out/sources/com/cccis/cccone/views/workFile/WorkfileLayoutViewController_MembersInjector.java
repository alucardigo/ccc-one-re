package com.cccis.cccone.views.workFile;

import android.content.Context;
import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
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
public final class WorkfileLayoutViewController_MembersInjector implements MembersInjector<WorkfileLayoutViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<Launcher> launcherProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IRepairMethodsService> repairMethodsServiceProvider;
    private final Provider<ResourceResolver> resolverProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private WorkfileLayoutViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<Launcher> provider8, Provider<AppViewModel> provider9, Provider<ResourceResolver> provider10, Provider<IClientFeatureService> provider11, Provider<UserSettingsService> provider12, Provider<AssetManager> provider13, Provider<IRepairMethodsService> provider14) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.launcherProvider = provider8;
        this.appViewModelProvider = provider9;
        this.resolverProvider = provider10;
        this.clientFeatureServiceProvider = provider11;
        this.userSettingsServiceProvider = provider12;
        this.assetManagerProvider = provider13;
        this.repairMethodsServiceProvider = provider14;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileLayoutViewController workfileLayoutViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(workfileLayoutViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(workfileLayoutViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(workfileLayoutViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(workfileLayoutViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(workfileLayoutViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(workfileLayoutViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(workfileLayoutViewController, this.contextProvider.get());
        injectLauncher(workfileLayoutViewController, this.launcherProvider.get());
        injectAppViewModel(workfileLayoutViewController, this.appViewModelProvider.get());
        injectResolver(workfileLayoutViewController, this.resolverProvider.get());
        injectClientFeatureService(workfileLayoutViewController, this.clientFeatureServiceProvider.get());
        injectUserSettingsService(workfileLayoutViewController, this.userSettingsServiceProvider.get());
        injectAssetManager(workfileLayoutViewController, this.assetManagerProvider.get());
        injectRepairMethodsService(workfileLayoutViewController, this.repairMethodsServiceProvider.get());
    }

    public static MembersInjector<WorkfileLayoutViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<Launcher> provider8, Provider<AppViewModel> provider9, Provider<ResourceResolver> provider10, Provider<IClientFeatureService> provider11, Provider<UserSettingsService> provider12, Provider<AssetManager> provider13, Provider<IRepairMethodsService> provider14) {
        return new WorkfileLayoutViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
    }

    public static void injectLauncher(WorkfileLayoutViewController workfileLayoutViewController, Launcher launcher) {
        workfileLayoutViewController.launcher = launcher;
    }

    public static void injectAppViewModel(WorkfileLayoutViewController workfileLayoutViewController, AppViewModel appViewModel) {
        workfileLayoutViewController.appViewModel = appViewModel;
    }

    public static void injectResolver(WorkfileLayoutViewController workfileLayoutViewController, ResourceResolver resourceResolver) {
        workfileLayoutViewController.resolver = resourceResolver;
    }

    public static void injectClientFeatureService(WorkfileLayoutViewController workfileLayoutViewController, IClientFeatureService iClientFeatureService) {
        workfileLayoutViewController.clientFeatureService = iClientFeatureService;
    }

    public static void injectUserSettingsService(WorkfileLayoutViewController workfileLayoutViewController, UserSettingsService userSettingsService) {
        workfileLayoutViewController.userSettingsService = userSettingsService;
    }

    public static void injectAssetManager(WorkfileLayoutViewController workfileLayoutViewController, AssetManager assetManager) {
        workfileLayoutViewController.assetManager = assetManager;
    }

    public static void injectRepairMethodsService(WorkfileLayoutViewController workfileLayoutViewController, IRepairMethodsService iRepairMethodsService) {
        workfileLayoutViewController.repairMethodsService = iRepairMethodsService;
    }
}
