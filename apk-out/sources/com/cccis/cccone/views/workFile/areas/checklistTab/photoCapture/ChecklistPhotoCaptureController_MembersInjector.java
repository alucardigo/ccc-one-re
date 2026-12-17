package com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture;

import android.content.Context;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ChecklistPhotoCaptureController_MembersInjector implements MembersInjector<ChecklistPhotoCaptureController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IWorkfilePhotoManager> workfilePhotoManagerProvider;

    private ChecklistPhotoCaptureController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AttachmentService> provider8, Provider<IWorkfilePhotoManager> provider9, Provider<IClientFeatureService> provider10) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.attachmentServiceProvider = provider8;
        this.workfilePhotoManagerProvider = provider9;
        this.clientFeatureServiceProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(ChecklistPhotoCaptureController checklistPhotoCaptureController) {
        ActivityViewController_MembersInjector.injectPermissionManager(checklistPhotoCaptureController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(checklistPhotoCaptureController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(checklistPhotoCaptureController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(checklistPhotoCaptureController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(checklistPhotoCaptureController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(checklistPhotoCaptureController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(checklistPhotoCaptureController, this.contextProvider.get());
        injectAttachmentService(checklistPhotoCaptureController, this.attachmentServiceProvider.get());
        injectWorkfilePhotoManager(checklistPhotoCaptureController, this.workfilePhotoManagerProvider.get());
        injectClientFeatureService(checklistPhotoCaptureController, this.clientFeatureServiceProvider.get());
    }

    public static MembersInjector<ChecklistPhotoCaptureController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AttachmentService> provider8, Provider<IWorkfilePhotoManager> provider9, Provider<IClientFeatureService> provider10) {
        return new ChecklistPhotoCaptureController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAttachmentService(ChecklistPhotoCaptureController checklistPhotoCaptureController, AttachmentService attachmentService) {
        checklistPhotoCaptureController.attachmentService = attachmentService;
    }

    public static void injectWorkfilePhotoManager(ChecklistPhotoCaptureController checklistPhotoCaptureController, IWorkfilePhotoManager iWorkfilePhotoManager) {
        checklistPhotoCaptureController.workfilePhotoManager = iWorkfilePhotoManager;
    }

    public static void injectClientFeatureService(ChecklistPhotoCaptureController checklistPhotoCaptureController, IClientFeatureService iClientFeatureService) {
        checklistPhotoCaptureController.clientFeatureService = iClientFeatureService;
    }
}
