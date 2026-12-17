package com.cccis.cccone.views.fastId.intro;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class FastIdIntroViewController_MembersInjector implements MembersInjector<FastIdIntroViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<FastIdIntroViewModel> viewModelProvider;

    private FastIdIntroViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<FastIdIntroViewModel> provider8, Provider<UINavigator> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.uiNavigatorProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FastIdIntroViewController fastIdIntroViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(fastIdIntroViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(fastIdIntroViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(fastIdIntroViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(fastIdIntroViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(fastIdIntroViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(fastIdIntroViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(fastIdIntroViewController, this.contextProvider.get());
        injectViewModel(fastIdIntroViewController, this.viewModelProvider.get());
        injectUiNavigator(fastIdIntroViewController, this.uiNavigatorProvider.get());
    }

    public static MembersInjector<FastIdIntroViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<FastIdIntroViewModel> provider8, Provider<UINavigator> provider9) {
        return new FastIdIntroViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(FastIdIntroViewController fastIdIntroViewController, FastIdIntroViewModel fastIdIntroViewModel) {
        fastIdIntroViewController.viewModel = fastIdIntroViewModel;
    }

    public static void injectUiNavigator(FastIdIntroViewController fastIdIntroViewController, UINavigator uINavigator) {
        fastIdIntroViewController.uiNavigator = uINavigator;
    }
}
