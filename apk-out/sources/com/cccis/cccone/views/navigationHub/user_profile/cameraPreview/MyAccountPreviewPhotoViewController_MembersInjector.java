package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MyAccountPreviewPhotoViewController_MembersInjector implements MembersInjector<MyAccountPreviewPhotoViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<UserProfileViewModel> viewModelProvider;

    private MyAccountPreviewPhotoViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UserProfileViewModel> provider8, Provider<AttachmentService> provider9, Provider<NetworkConnectivityService> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.attachmentServiceProvider = provider9;
        this.networkConnectivityServiceProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(myAccountPreviewPhotoViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(myAccountPreviewPhotoViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(myAccountPreviewPhotoViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(myAccountPreviewPhotoViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(myAccountPreviewPhotoViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(myAccountPreviewPhotoViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(myAccountPreviewPhotoViewController, this.contextProvider.get());
        injectViewModel(myAccountPreviewPhotoViewController, this.viewModelProvider.get());
        injectAttachmentService(myAccountPreviewPhotoViewController, this.attachmentServiceProvider.get());
        injectNetworkConnectivityService(myAccountPreviewPhotoViewController, this.networkConnectivityServiceProvider.get());
    }

    public static MembersInjector<MyAccountPreviewPhotoViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UserProfileViewModel> provider8, Provider<AttachmentService> provider9, Provider<NetworkConnectivityService> provider10) {
        return new MyAccountPreviewPhotoViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectViewModel(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, UserProfileViewModel userProfileViewModel) {
        myAccountPreviewPhotoViewController.viewModel = userProfileViewModel;
    }

    public static void injectAttachmentService(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, AttachmentService attachmentService) {
        myAccountPreviewPhotoViewController.attachmentService = attachmentService;
    }

    public static void injectNetworkConnectivityService(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, NetworkConnectivityService networkConnectivityService) {
        myAccountPreviewPhotoViewController.networkConnectivityService = networkConnectivityService;
    }
}
