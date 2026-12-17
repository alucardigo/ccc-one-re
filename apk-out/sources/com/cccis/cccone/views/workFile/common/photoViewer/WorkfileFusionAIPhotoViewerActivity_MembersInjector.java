package com.cccis.cccone.views.workFile.common.photoViewer;

import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase_MembersInjector;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileFusionAIPhotoViewerActivity_MembersInjector implements MembersInjector<WorkfileFusionAIPhotoViewerActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private WorkfileFusionAIPhotoViewerActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<UserSettingsService> provider6) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workfileRepositoryProvider = provider5;
        this.userSettingsServiceProvider = provider6;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity) {
        BaseActivity_MembersInjector.injectAppDialog(workfileFusionAIPhotoViewerActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(workfileFusionAIPhotoViewerActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(workfileFusionAIPhotoViewerActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(workfileFusionAIPhotoViewerActivity, this.analyticsServiceProvider.get());
        WorkfileActivityBase_MembersInjector.injectWorkfileRepository(workfileFusionAIPhotoViewerActivity, this.workfileRepositoryProvider.get());
        injectUserSettingsService(workfileFusionAIPhotoViewerActivity, this.userSettingsServiceProvider.get());
    }

    public static MembersInjector<WorkfileFusionAIPhotoViewerActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<UserSettingsService> provider6) {
        return new WorkfileFusionAIPhotoViewerActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static void injectUserSettingsService(WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity, UserSettingsService userSettingsService) {
        workfileFusionAIPhotoViewerActivity.userSettingsService = userSettingsService;
    }
}
