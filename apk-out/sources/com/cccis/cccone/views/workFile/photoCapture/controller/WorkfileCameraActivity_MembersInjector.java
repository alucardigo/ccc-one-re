package com.cccis.cccone.views.workFile.photoCapture.controller;

import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileCameraActivity_MembersInjector implements MembersInjector<WorkfileCameraActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private WorkfileCameraActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workfileRepositoryProvider = provider5;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileCameraActivity workfileCameraActivity) {
        BaseActivity_MembersInjector.injectAppDialog(workfileCameraActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(workfileCameraActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(workfileCameraActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(workfileCameraActivity, this.analyticsServiceProvider.get());
        injectWorkfileRepository(workfileCameraActivity, this.workfileRepositoryProvider.get());
    }

    public static MembersInjector<WorkfileCameraActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5) {
        return new WorkfileCameraActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectWorkfileRepository(WorkfileCameraActivity workfileCameraActivity, IWorkfileRepository iWorkfileRepository) {
        workfileCameraActivity.workfileRepository = iWorkfileRepository;
    }
}
