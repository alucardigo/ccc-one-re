package com.cccis.cccone.views.home;

import android.content.Context;
import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.framework.core.android.configuration.UserSettingsService;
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
public final class HomeViewController_MembersInjector implements MembersInjector<HomeViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<BeamerFeedViewModel> beamerFeedVMProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<WorkfileSearchViewModel> searchViewModelProvider;
    private final Provider<IRFSharedPreferences> sharedPrefProvider;
    private final Provider<TileViewControllerFactory> tileViewControllerFactoryProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;
    private final Provider<HomeViewModel> viewModelProvider;

    private HomeViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<HomeViewModel> provider8, Provider<BeamerFeedViewModel> provider9, Provider<TileViewControllerFactory> provider10, Provider<UINavigator> provider11, Provider<AppViewModel> provider12, Provider<UserSettingsService> provider13, Provider<WorkfileSearchViewModel> provider14, Provider<IRFSharedPreferences> provider15, Provider<AssetManager> provider16) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.beamerFeedVMProvider = provider9;
        this.tileViewControllerFactoryProvider = provider10;
        this.uiNavigatorProvider = provider11;
        this.appViewModelProvider = provider12;
        this.userSettingsServiceProvider = provider13;
        this.searchViewModelProvider = provider14;
        this.sharedPrefProvider = provider15;
        this.assetManagerProvider = provider16;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(HomeViewController homeViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(homeViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(homeViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(homeViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(homeViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(homeViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(homeViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(homeViewController, this.contextProvider.get());
        injectViewModel(homeViewController, this.viewModelProvider.get());
        injectBeamerFeedVM(homeViewController, this.beamerFeedVMProvider.get());
        injectTileViewControllerFactory(homeViewController, this.tileViewControllerFactoryProvider.get());
        injectUiNavigator(homeViewController, this.uiNavigatorProvider.get());
        injectAppViewModel(homeViewController, this.appViewModelProvider.get());
        injectUserSettingsService(homeViewController, this.userSettingsServiceProvider.get());
        injectSearchViewModel(homeViewController, this.searchViewModelProvider.get());
        injectSharedPref(homeViewController, this.sharedPrefProvider.get());
        injectAssetManager(homeViewController, this.assetManagerProvider.get());
    }

    public static MembersInjector<HomeViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<HomeViewModel> provider8, Provider<BeamerFeedViewModel> provider9, Provider<TileViewControllerFactory> provider10, Provider<UINavigator> provider11, Provider<AppViewModel> provider12, Provider<UserSettingsService> provider13, Provider<WorkfileSearchViewModel> provider14, Provider<IRFSharedPreferences> provider15, Provider<AssetManager> provider16) {
        return new HomeViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static void injectViewModel(HomeViewController homeViewController, HomeViewModel homeViewModel) {
        homeViewController.viewModel = homeViewModel;
    }

    public static void injectBeamerFeedVM(HomeViewController homeViewController, BeamerFeedViewModel beamerFeedViewModel) {
        homeViewController.beamerFeedVM = beamerFeedViewModel;
    }

    public static void injectTileViewControllerFactory(HomeViewController homeViewController, TileViewControllerFactory tileViewControllerFactory) {
        homeViewController.tileViewControllerFactory = tileViewControllerFactory;
    }

    public static void injectUiNavigator(HomeViewController homeViewController, UINavigator uINavigator) {
        homeViewController.uiNavigator = uINavigator;
    }

    public static void injectAppViewModel(HomeViewController homeViewController, AppViewModel appViewModel) {
        homeViewController.appViewModel = appViewModel;
    }

    public static void injectUserSettingsService(HomeViewController homeViewController, UserSettingsService userSettingsService) {
        homeViewController.userSettingsService = userSettingsService;
    }

    public static void injectSearchViewModel(HomeViewController homeViewController, WorkfileSearchViewModel workfileSearchViewModel) {
        homeViewController.searchViewModel = workfileSearchViewModel;
    }

    public static void injectSharedPref(HomeViewController homeViewController, IRFSharedPreferences iRFSharedPreferences) {
        homeViewController.sharedPref = iRFSharedPreferences;
    }

    public static void injectAssetManager(HomeViewController homeViewController, AssetManager assetManager) {
        homeViewController.assetManager = assetManager;
    }
}
