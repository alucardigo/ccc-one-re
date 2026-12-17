package com.cccis.cccone.views.myPay.web;

import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MyPayWebActivity_MembersInjector implements MembersInjector<MyPayWebActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<SecureFileSystemCache<?>> fsCacheProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<HRPayrollManagementApiProvider> payrollApiProvider;
    private final Provider<UserSettingsService> settingsServiceProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private MyPayWebActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<UserSettingsService> provider5, Provider<NetworkConnectivityService> provider6, Provider<AppViewModel> provider7, Provider<HRPayrollManagementApiProvider> provider8, Provider<AssetManager> provider9, Provider<Bus> provider10, Provider<SecureFileSystemCache<?>> provider11, Provider<UserSettingsService> provider12) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.userSettingsServiceProvider = provider5;
        this.networkConnectivityServiceProvider = provider6;
        this.appViewModelProvider = provider7;
        this.payrollApiProvider = provider8;
        this.assetManagerProvider = provider9;
        this.eventBusProvider = provider10;
        this.fsCacheProvider = provider11;
        this.settingsServiceProvider = provider12;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MyPayWebActivity myPayWebActivity) {
        BaseActivity_MembersInjector.injectAppDialog(myPayWebActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(myPayWebActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(myPayWebActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(myPayWebActivity, this.analyticsServiceProvider.get());
        injectUserSettingsService(myPayWebActivity, this.userSettingsServiceProvider.get());
        injectNetworkConnectivityService(myPayWebActivity, this.networkConnectivityServiceProvider.get());
        injectAppViewModel(myPayWebActivity, this.appViewModelProvider.get());
        injectPayrollApiProvider(myPayWebActivity, this.payrollApiProvider.get());
        injectAssetManager(myPayWebActivity, this.assetManagerProvider.get());
        injectEventBus(myPayWebActivity, this.eventBusProvider.get());
        injectFsCache(myPayWebActivity, this.fsCacheProvider.get());
        injectSettingsService(myPayWebActivity, this.settingsServiceProvider.get());
    }

    public static MembersInjector<MyPayWebActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<UserSettingsService> provider5, Provider<NetworkConnectivityService> provider6, Provider<AppViewModel> provider7, Provider<HRPayrollManagementApiProvider> provider8, Provider<AssetManager> provider9, Provider<Bus> provider10, Provider<SecureFileSystemCache<?>> provider11, Provider<UserSettingsService> provider12) {
        return new MyPayWebActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectUserSettingsService(MyPayWebActivity myPayWebActivity, UserSettingsService userSettingsService) {
        myPayWebActivity.userSettingsService = userSettingsService;
    }

    public static void injectNetworkConnectivityService(MyPayWebActivity myPayWebActivity, NetworkConnectivityService networkConnectivityService) {
        myPayWebActivity.networkConnectivityService = networkConnectivityService;
    }

    public static void injectAppViewModel(MyPayWebActivity myPayWebActivity, AppViewModel appViewModel) {
        myPayWebActivity.appViewModel = appViewModel;
    }

    public static void injectPayrollApiProvider(MyPayWebActivity myPayWebActivity, HRPayrollManagementApiProvider hRPayrollManagementApiProvider) {
        myPayWebActivity.payrollApiProvider = hRPayrollManagementApiProvider;
    }

    public static void injectAssetManager(MyPayWebActivity myPayWebActivity, AssetManager assetManager) {
        myPayWebActivity.assetManager = assetManager;
    }

    public static void injectEventBus(MyPayWebActivity myPayWebActivity, Bus bus) {
        myPayWebActivity.eventBus = bus;
    }

    public static void injectFsCache(MyPayWebActivity myPayWebActivity, SecureFileSystemCache<?> secureFileSystemCache) {
        myPayWebActivity.fsCache = secureFileSystemCache;
    }

    public static void injectSettingsService(MyPayWebActivity myPayWebActivity, UserSettingsService userSettingsService) {
        myPayWebActivity.settingsService = userSettingsService;
    }
}
