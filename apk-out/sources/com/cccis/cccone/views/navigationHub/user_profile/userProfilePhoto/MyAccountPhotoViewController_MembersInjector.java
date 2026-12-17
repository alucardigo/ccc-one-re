package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MyAccountPhotoViewController_MembersInjector implements MembersInjector<MyAccountPhotoViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<UserProfileViewModel> viewModelProvider;

    private MyAccountPhotoViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UserProfileViewModel> provider8, Provider<AttachmentService> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.viewModelProvider = provider8;
        this.attachmentServiceProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MyAccountPhotoViewController myAccountPhotoViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(myAccountPhotoViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(myAccountPhotoViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(myAccountPhotoViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(myAccountPhotoViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(myAccountPhotoViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(myAccountPhotoViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(myAccountPhotoViewController, this.contextProvider.get());
        injectViewModel(myAccountPhotoViewController, this.viewModelProvider.get());
        injectAttachmentService(myAccountPhotoViewController, this.attachmentServiceProvider.get());
    }

    public static MembersInjector<MyAccountPhotoViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<UserProfileViewModel> provider8, Provider<AttachmentService> provider9) {
        return new MyAccountPhotoViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectViewModel(MyAccountPhotoViewController myAccountPhotoViewController, UserProfileViewModel userProfileViewModel) {
        myAccountPhotoViewController.viewModel = userProfileViewModel;
    }

    public static void injectAttachmentService(MyAccountPhotoViewController myAccountPhotoViewController, AttachmentService attachmentService) {
        myAccountPhotoViewController.attachmentService = attachmentService;
    }
}
