package com.cccis.cccone.views.common.roSearch;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RoSearchActivity_MembersInjector implements MembersInjector<RoSearchActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<QuickSearchViewModel> quickSearchViewModelProvider;
    private final Provider<WorkfileSearchViewModel> searchViewModelProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<IWorkfileSearchService> workfileSearchServiceProvider;

    private RoSearchActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<AppViewModel> provider5, Provider<AttachmentService> provider6, Provider<WorkfileSearchViewModel> provider7, Provider<QuickSearchViewModel> provider8, Provider<IWorkfileSearchService> provider9) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.appViewModelProvider = provider5;
        this.attachmentServiceProvider = provider6;
        this.searchViewModelProvider = provider7;
        this.quickSearchViewModelProvider = provider8;
        this.workfileSearchServiceProvider = provider9;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(RoSearchActivity roSearchActivity) {
        BaseActivity_MembersInjector.injectAppDialog(roSearchActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(roSearchActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(roSearchActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(roSearchActivity, this.analyticsServiceProvider.get());
        injectAppViewModel(roSearchActivity, this.appViewModelProvider.get());
        injectAttachmentService(roSearchActivity, this.attachmentServiceProvider.get());
        injectSearchViewModel(roSearchActivity, this.searchViewModelProvider.get());
        injectQuickSearchViewModel(roSearchActivity, this.quickSearchViewModelProvider.get());
        injectWorkfileSearchService(roSearchActivity, this.workfileSearchServiceProvider.get());
    }

    public static MembersInjector<RoSearchActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<AppViewModel> provider5, Provider<AttachmentService> provider6, Provider<WorkfileSearchViewModel> provider7, Provider<QuickSearchViewModel> provider8, Provider<IWorkfileSearchService> provider9) {
        return new RoSearchActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAppViewModel(RoSearchActivity roSearchActivity, AppViewModel appViewModel) {
        roSearchActivity.appViewModel = appViewModel;
    }

    public static void injectAttachmentService(RoSearchActivity roSearchActivity, AttachmentService attachmentService) {
        roSearchActivity.attachmentService = attachmentService;
    }

    public static void injectSearchViewModel(RoSearchActivity roSearchActivity, WorkfileSearchViewModel workfileSearchViewModel) {
        roSearchActivity.searchViewModel = workfileSearchViewModel;
    }

    public static void injectQuickSearchViewModel(RoSearchActivity roSearchActivity, QuickSearchViewModel quickSearchViewModel) {
        roSearchActivity.quickSearchViewModel = quickSearchViewModel;
    }

    public static void injectWorkfileSearchService(RoSearchActivity roSearchActivity, IWorkfileSearchService iWorkfileSearchService) {
        roSearchActivity.workfileSearchService = iWorkfileSearchService;
    }
}
