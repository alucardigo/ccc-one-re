package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class UserProfileCameraPreviewNavigationController_MembersInjector implements MembersInjector<UserProfileCameraPreviewNavigationController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;

    private UserProfileCameraPreviewNavigationController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SharedStateManager> provider8) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.sharedStateManagerProvider = provider8;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(UserProfileCameraPreviewNavigationController userProfileCameraPreviewNavigationController) {
        ActivityViewController_MembersInjector.injectPermissionManager(userProfileCameraPreviewNavigationController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(userProfileCameraPreviewNavigationController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(userProfileCameraPreviewNavigationController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(userProfileCameraPreviewNavigationController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(userProfileCameraPreviewNavigationController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(userProfileCameraPreviewNavigationController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(userProfileCameraPreviewNavigationController, this.contextProvider.get());
        injectSharedStateManager(userProfileCameraPreviewNavigationController, this.sharedStateManagerProvider.get());
    }

    public static MembersInjector<UserProfileCameraPreviewNavigationController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<SharedStateManager> provider8) {
        return new UserProfileCameraPreviewNavigationController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectSharedStateManager(UserProfileCameraPreviewNavigationController userProfileCameraPreviewNavigationController, SharedStateManager sharedStateManager) {
        userProfileCameraPreviewNavigationController.sharedStateManager = sharedStateManager;
    }
}
