package com.cccis.cccone.views.home.home_main.ccc_news;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.tools.Launcher;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class CCCNewsViewController_MembersInjector implements MembersInjector<CCCNewsViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<Launcher> launcherProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<CCCNewsViewModel> viewModelProvider;

    private CCCNewsViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<CCCNewsViewModel> provider8, Provider<Launcher> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.launcherProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CCCNewsViewController cCCNewsViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(cCCNewsViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(cCCNewsViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(cCCNewsViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(cCCNewsViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(cCCNewsViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(cCCNewsViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(cCCNewsViewController, this.contextProvider.get());
        injectViewModel(cCCNewsViewController, this.viewModelProvider.get());
        injectLauncher(cCCNewsViewController, this.launcherProvider.get());
    }

    public static MembersInjector<CCCNewsViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<CCCNewsViewModel> provider8, Provider<Launcher> provider9) {
        return new CCCNewsViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(CCCNewsViewController cCCNewsViewController, CCCNewsViewModel cCCNewsViewModel) {
        cCCNewsViewController.viewModel = cCCNewsViewModel;
    }

    public static void injectLauncher(CCCNewsViewController cCCNewsViewController, Launcher launcher) {
        cCCNewsViewController.launcher = launcher;
    }
}
