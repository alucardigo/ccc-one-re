package com.cccis.cccone.views.myAccount;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MyAccountViewController_MembersInjector implements MembersInjector<MyAccountViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<MyAccountCache> cacheProvider;
    private final Provider<NetworkConnectivityService> connectivityServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<ResourceResolver> resourcesProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UINavigator> uiNavigatorProvider;
    private final Provider<UserProfileViewModel> userProfileViewModelProvider;
    private final Provider<IWorkerService> workerServiceProvider;

    private MyAccountViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IWorkerService> provider8, Provider<AppViewModel> provider9, Provider<ResourceResolver> provider10, Provider<BitmapProviderFactory> provider11, Provider<NetworkConnectivityService> provider12, Provider<MyAccountCache> provider13, Provider<AttachmentService> provider14, Provider<AuthenticationResponseProvider> provider15, Provider<SharedStateManager> provider16, Provider<UINavigator> provider17, Provider<UserProfileViewModel> provider18) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.workerServiceProvider = provider8;
        this.appViewModelProvider = provider9;
        this.resourcesProvider = provider10;
        this.bitmapProviderFactoryProvider = provider11;
        this.connectivityServiceProvider = provider12;
        this.cacheProvider = provider13;
        this.attachmentServiceProvider = provider14;
        this.authenticationResponseProvider = provider15;
        this.sharedStateManagerProvider = provider16;
        this.uiNavigatorProvider = provider17;
        this.userProfileViewModelProvider = provider18;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MyAccountViewController myAccountViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(myAccountViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(myAccountViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(myAccountViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(myAccountViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(myAccountViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(myAccountViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(myAccountViewController, this.contextProvider.get());
        injectWorkerService(myAccountViewController, this.workerServiceProvider.get());
        injectAppViewModel(myAccountViewController, this.appViewModelProvider.get());
        injectResources(myAccountViewController, this.resourcesProvider.get());
        injectBitmapProviderFactory(myAccountViewController, this.bitmapProviderFactoryProvider.get());
        injectConnectivityService(myAccountViewController, this.connectivityServiceProvider.get());
        injectCache(myAccountViewController, this.cacheProvider.get());
        injectAttachmentService(myAccountViewController, this.attachmentServiceProvider.get());
        injectAuthenticationResponseProvider(myAccountViewController, this.authenticationResponseProvider.get());
        injectSharedStateManager(myAccountViewController, this.sharedStateManagerProvider.get());
        injectUiNavigator(myAccountViewController, this.uiNavigatorProvider.get());
        injectUserProfileViewModel(myAccountViewController, this.userProfileViewModelProvider.get());
    }

    public static MembersInjector<MyAccountViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<IWorkerService> provider8, Provider<AppViewModel> provider9, Provider<ResourceResolver> provider10, Provider<BitmapProviderFactory> provider11, Provider<NetworkConnectivityService> provider12, Provider<MyAccountCache> provider13, Provider<AttachmentService> provider14, Provider<AuthenticationResponseProvider> provider15, Provider<SharedStateManager> provider16, Provider<UINavigator> provider17, Provider<UserProfileViewModel> provider18) {
        return new MyAccountViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18);
    }

    public static void injectWorkerService(MyAccountViewController myAccountViewController, IWorkerService iWorkerService) {
        myAccountViewController.workerService = iWorkerService;
    }

    public static void injectAppViewModel(MyAccountViewController myAccountViewController, AppViewModel appViewModel) {
        myAccountViewController.appViewModel = appViewModel;
    }

    public static void injectResources(MyAccountViewController myAccountViewController, ResourceResolver resourceResolver) {
        myAccountViewController.resources = resourceResolver;
    }

    public static void injectBitmapProviderFactory(MyAccountViewController myAccountViewController, BitmapProviderFactory bitmapProviderFactory) {
        myAccountViewController.bitmapProviderFactory = bitmapProviderFactory;
    }

    public static void injectConnectivityService(MyAccountViewController myAccountViewController, NetworkConnectivityService networkConnectivityService) {
        myAccountViewController.connectivityService = networkConnectivityService;
    }

    public static void injectCache(MyAccountViewController myAccountViewController, MyAccountCache myAccountCache) {
        myAccountViewController.cache = myAccountCache;
    }

    public static void injectAttachmentService(MyAccountViewController myAccountViewController, AttachmentService attachmentService) {
        myAccountViewController.attachmentService = attachmentService;
    }

    public static void injectAuthenticationResponseProvider(MyAccountViewController myAccountViewController, AuthenticationResponseProvider authenticationResponseProvider) {
        myAccountViewController.authenticationResponseProvider = authenticationResponseProvider;
    }

    public static void injectSharedStateManager(MyAccountViewController myAccountViewController, SharedStateManager sharedStateManager) {
        myAccountViewController.sharedStateManager = sharedStateManager;
    }

    public static void injectUiNavigator(MyAccountViewController myAccountViewController, UINavigator uINavigator) {
        myAccountViewController.uiNavigator = uINavigator;
    }

    public static void injectUserProfileViewModel(MyAccountViewController myAccountViewController, UserProfileViewModel userProfileViewModel) {
        myAccountViewController.userProfileViewModel = userProfileViewModel;
    }
}
