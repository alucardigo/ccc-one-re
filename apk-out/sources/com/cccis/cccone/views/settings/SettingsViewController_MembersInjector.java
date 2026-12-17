package com.cccis.cccone.views.settings;

import android.content.Context;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SettingsViewController_MembersInjector implements MembersInjector<SettingsViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IRFSharedPreferences> sharedPreferencesProvider;
    private final Provider<SettingsViewModel> viewModelProvider;

    private SettingsViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SettingsViewModel> provider8, Provider<IRFSharedPreferences> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.sharedPreferencesProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SettingsViewController settingsViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(settingsViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(settingsViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(settingsViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(settingsViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(settingsViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(settingsViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(settingsViewController, this.contextProvider.get());
        injectViewModel(settingsViewController, this.viewModelProvider.get());
        injectSharedPreferences(settingsViewController, this.sharedPreferencesProvider.get());
    }

    public static MembersInjector<SettingsViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SettingsViewModel> provider8, Provider<IRFSharedPreferences> provider9) {
        return new SettingsViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(SettingsViewController settingsViewController, SettingsViewModel settingsViewModel) {
        settingsViewController.viewModel = settingsViewModel;
    }

    public static void injectSharedPreferences(SettingsViewController settingsViewController, IRFSharedPreferences iRFSharedPreferences) {
        settingsViewController.sharedPreferences = iRFSharedPreferences;
    }
}
