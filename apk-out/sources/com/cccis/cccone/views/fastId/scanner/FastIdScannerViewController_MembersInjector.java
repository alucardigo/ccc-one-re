package com.cccis.cccone.views.fastId.scanner;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.fastId.FastIdViewModel;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class FastIdScannerViewController_MembersInjector implements MembersInjector<FastIdScannerViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IVibrateBeepManager> hapticFeedbackProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SharedStateManager> sharedStateMangerProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<FastIdViewModel> viewModelProvider;
    private final Provider<IWorkfileLauncher> workfileLauncherProvider;

    private FastIdScannerViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IVibrateBeepManager> provider8, Provider<FastIdViewModel> provider9, Provider<IWorkfileLauncher> provider10, Provider<UINavigator> provider11, Provider<SharedStateManager> provider12) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.hapticFeedbackProvider = provider8;
        this.viewModelProvider = provider9;
        this.workfileLauncherProvider = provider10;
        this.uiNavigatorProvider = provider11;
        this.sharedStateMangerProvider = provider12;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FastIdScannerViewController fastIdScannerViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(fastIdScannerViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(fastIdScannerViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(fastIdScannerViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(fastIdScannerViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(fastIdScannerViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(fastIdScannerViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(fastIdScannerViewController, this.contextProvider.get());
        injectHapticFeedback(fastIdScannerViewController, this.hapticFeedbackProvider.get());
        injectViewModel(fastIdScannerViewController, this.viewModelProvider.get());
        injectWorkfileLauncher(fastIdScannerViewController, this.workfileLauncherProvider.get());
        injectUiNavigator(fastIdScannerViewController, this.uiNavigatorProvider.get());
        injectSharedStateManger(fastIdScannerViewController, this.sharedStateMangerProvider.get());
    }

    public static MembersInjector<FastIdScannerViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IVibrateBeepManager> provider8, Provider<FastIdViewModel> provider9, Provider<IWorkfileLauncher> provider10, Provider<UINavigator> provider11, Provider<SharedStateManager> provider12) {
        return new FastIdScannerViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectHapticFeedback(FastIdScannerViewController fastIdScannerViewController, IVibrateBeepManager iVibrateBeepManager) {
        fastIdScannerViewController.hapticFeedback = iVibrateBeepManager;
    }

    public static void injectViewModel(FastIdScannerViewController fastIdScannerViewController, FastIdViewModel fastIdViewModel) {
        fastIdScannerViewController.viewModel = fastIdViewModel;
    }

    public static void injectWorkfileLauncher(FastIdScannerViewController fastIdScannerViewController, IWorkfileLauncher iWorkfileLauncher) {
        fastIdScannerViewController.workfileLauncher = iWorkfileLauncher;
    }

    public static void injectUiNavigator(FastIdScannerViewController fastIdScannerViewController, UINavigator uINavigator) {
        fastIdScannerViewController.uiNavigator = uINavigator;
    }

    public static void injectSharedStateManger(FastIdScannerViewController fastIdScannerViewController, SharedStateManager sharedStateManager) {
        fastIdScannerViewController.sharedStateManger = sharedStateManager;
    }
}
