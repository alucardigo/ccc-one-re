package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.cccone.views.home.workfileSearch.viewModels.MruWorkfilesViewModel;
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
public final class RecentWorkfilesViewController_MembersInjector implements MembersInjector<RecentWorkfilesViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<MruWorkfilesViewModel> mruWorkfilesViewModelProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IRFSharedPreferences> preferencesProvider;
    private final Provider<WorkfilePerfTracer> workfilePerfTracerProvider;

    private RecentWorkfilesViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<WorkfilePerfTracer> provider9, Provider<MruWorkfilesViewModel> provider10, Provider<IRFSharedPreferences> provider11) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.bitmapProviderFactoryProvider = provider8;
        this.workfilePerfTracerProvider = provider9;
        this.mruWorkfilesViewModelProvider = provider10;
        this.preferencesProvider = provider11;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(RecentWorkfilesViewController recentWorkfilesViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(recentWorkfilesViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(recentWorkfilesViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(recentWorkfilesViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(recentWorkfilesViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(recentWorkfilesViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(recentWorkfilesViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(recentWorkfilesViewController, this.contextProvider.get());
        WorkFileSearchListViewController_MembersInjector.injectBitmapProviderFactory(recentWorkfilesViewController, this.bitmapProviderFactoryProvider.get());
        WorkFileSearchListViewController_MembersInjector.injectWorkfilePerfTracer(recentWorkfilesViewController, this.workfilePerfTracerProvider.get());
        injectMruWorkfilesViewModel(recentWorkfilesViewController, this.mruWorkfilesViewModelProvider.get());
        injectPreferences(recentWorkfilesViewController, this.preferencesProvider.get());
    }

    public static MembersInjector<RecentWorkfilesViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<BitmapProviderFactory> provider8, Provider<WorkfilePerfTracer> provider9, Provider<MruWorkfilesViewModel> provider10, Provider<IRFSharedPreferences> provider11) {
        return new RecentWorkfilesViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectMruWorkfilesViewModel(RecentWorkfilesViewController recentWorkfilesViewController, MruWorkfilesViewModel mruWorkfilesViewModel) {
        recentWorkfilesViewController.mruWorkfilesViewModel = mruWorkfilesViewModel;
    }

    public static void injectPreferences(RecentWorkfilesViewController recentWorkfilesViewController, IRFSharedPreferences iRFSharedPreferences) {
        recentWorkfilesViewController.preferences = iRFSharedPreferences;
    }
}
