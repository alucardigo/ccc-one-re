package com.cccis.cccone.views.parts.invoicing;

import android.content.Context;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController_MembersInjector;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class InvoicesViewController_MembersInjector implements MembersInjector<InvoicesViewController> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<BusyIndicator> busyIndicatorProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<IAndroidPendoService> pendoServiceProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;

    private InvoicesViewController_MembersInjector(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AttachmentService> provider8, Provider<IAndroidPendoService> provider9) {
        this.permissionManagerProvider = provider;
        this.analyticsServiceProvider = provider2;
        this.keyboardManagerProvider = provider3;
        this.appDialogProvider = provider4;
        this.busyIndicatorProvider = provider5;
        this.eventBusProvider = provider6;
        this.contextProvider = provider7;
        this.attachmentServiceProvider = provider8;
        this.pendoServiceProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(InvoicesViewController invoicesViewController) {
        ActivityViewController_MembersInjector.injectPermissionManager(invoicesViewController, this.permissionManagerProvider.get());
        ActivityViewController_MembersInjector.injectAnalyticsService(invoicesViewController, this.analyticsServiceProvider.get());
        ActivityViewController_MembersInjector.injectKeyboardManager(invoicesViewController, this.keyboardManagerProvider.get());
        ActivityViewController_MembersInjector.injectAppDialog(invoicesViewController, this.appDialogProvider.get());
        ActivityViewController_MembersInjector.injectBusyIndicator(invoicesViewController, this.busyIndicatorProvider.get());
        ActivityViewController_MembersInjector.injectEventBus(invoicesViewController, this.eventBusProvider.get());
        ActivityViewController_MembersInjector.injectContext(invoicesViewController, this.contextProvider.get());
        injectAttachmentService(invoicesViewController, this.attachmentServiceProvider.get());
        injectPendoService(invoicesViewController, this.pendoServiceProvider.get());
    }

    public static MembersInjector<InvoicesViewController> create(Provider<IPermissionManager> provider, Provider<IAnalyticsService> provider2, Provider<KeyboardManager> provider3, Provider<ApplicationDialog> provider4, Provider<BusyIndicator> provider5, Provider<Bus> provider6, Provider<Context> provider7, Provider<AttachmentService> provider8, Provider<IAndroidPendoService> provider9) {
        return new InvoicesViewController_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAttachmentService(InvoicesViewController invoicesViewController, AttachmentService attachmentService) {
        invoicesViewController.attachmentService = attachmentService;
    }

    public static void injectPendoService(InvoicesViewController invoicesViewController, IAndroidPendoService iAndroidPendoService) {
        invoicesViewController.pendoService = iAndroidPendoService;
    }
}
