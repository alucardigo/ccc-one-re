package com.cccis.cccone.views.navigationHub.user_profile;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.UINavigator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class UserProfilePhotoCaptureController_MembersInjector implements MembersInjector<UserProfilePhotoCaptureController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<BitmapCache> bitmapCacheProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<UINavigator> navigatorProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UserProfileViewModel> userProfileViewModelProvider;

    private UserProfilePhotoCaptureController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SharedStateManager> provider8, Provider<UserProfileViewModel> provider9, Provider<AttachmentService> provider10, Provider<UINavigator> provider11, Provider<BitmapCache> provider12) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.sharedStateManagerProvider = provider8;
        this.userProfileViewModelProvider = provider9;
        this.attachmentServiceProvider = provider10;
        this.navigatorProvider = provider11;
        this.bitmapCacheProvider = provider12;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(UserProfilePhotoCaptureController userProfilePhotoCaptureController) {
        ActivityViewController_MembersInjector.injectPermissionManager(userProfilePhotoCaptureController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(userProfilePhotoCaptureController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(userProfilePhotoCaptureController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(userProfilePhotoCaptureController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(userProfilePhotoCaptureController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(userProfilePhotoCaptureController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(userProfilePhotoCaptureController, this.contextProvider.get());
        injectSharedStateManager(userProfilePhotoCaptureController, this.sharedStateManagerProvider.get());
        injectUserProfileViewModel(userProfilePhotoCaptureController, this.userProfileViewModelProvider.get());
        injectAttachmentService(userProfilePhotoCaptureController, this.attachmentServiceProvider.get());
        injectNavigator(userProfilePhotoCaptureController, this.navigatorProvider.get());
        injectBitmapCache(userProfilePhotoCaptureController, this.bitmapCacheProvider.get());
    }

    public static MembersInjector<UserProfilePhotoCaptureController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SharedStateManager> provider8, Provider<UserProfileViewModel> provider9, Provider<AttachmentService> provider10, Provider<UINavigator> provider11, Provider<BitmapCache> provider12) {
        return new UserProfilePhotoCaptureController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectSharedStateManager(UserProfilePhotoCaptureController userProfilePhotoCaptureController, SharedStateManager sharedStateManager) {
        userProfilePhotoCaptureController.sharedStateManager = sharedStateManager;
    }

    public static void injectUserProfileViewModel(UserProfilePhotoCaptureController userProfilePhotoCaptureController, UserProfileViewModel userProfileViewModel) {
        userProfilePhotoCaptureController.userProfileViewModel = userProfileViewModel;
    }

    public static void injectAttachmentService(UserProfilePhotoCaptureController userProfilePhotoCaptureController, AttachmentService attachmentService) {
        userProfilePhotoCaptureController.attachmentService = attachmentService;
    }

    public static void injectNavigator(UserProfilePhotoCaptureController userProfilePhotoCaptureController, UINavigator uINavigator) {
        userProfilePhotoCaptureController.navigator = uINavigator;
    }

    public static void injectBitmapCache(UserProfilePhotoCaptureController userProfilePhotoCaptureController, BitmapCache bitmapCache) {
        userProfilePhotoCaptureController.bitmapCache = bitmapCache;
    }
}
