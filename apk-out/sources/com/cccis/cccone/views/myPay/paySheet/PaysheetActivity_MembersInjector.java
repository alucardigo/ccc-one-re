package com.cccis.cccone.views.myPay.paySheet;

import android.content.res.AssetManager;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PaysheetActivity_MembersInjector implements MembersInjector<PaysheetActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AssetManager> assetManagerProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<OneCoreApiProvider> corePayrollMgmtApiProvider;
    private final Provider<SecureFileSystemCache<?>> fsCacheProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<HRPayrollManagementApiProvider> payrollApiProvider;
    private final Provider<PaysheetCache> paysheetCacheProvider;
    private final Provider<IAndroidPendoService> pendoServiceProvider;
    private final Provider<PermissionUtil> permissionUtilProvider;
    private final Provider<QuickSearchViewModel> quickSearchViewModelProvider;
    private final Provider<WorkfileSearchViewModel> searchViewModelProvider;
    private final Provider<UserSettingsService> settingsServiceProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<IWorkfileService> workfileServiceProvider;

    private PaysheetActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<AppViewModel> provider5, Provider<SecureFileSystemCache<?>> provider6, Provider<IWorkfileService> provider7, Provider<OneCoreApiProvider> provider8, Provider<HRPayrollManagementApiProvider> provider9, Provider<PermissionUtil> provider10, Provider<PaysheetCache> provider11, Provider<WorkfileSearchViewModel> provider12, Provider<QuickSearchViewModel> provider13, Provider<AttachmentService> provider14, Provider<UserSettingsService> provider15, Provider<AssetManager> provider16, Provider<IAndroidPendoService> provider17) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.appViewModelProvider = provider5;
        this.fsCacheProvider = provider6;
        this.workfileServiceProvider = provider7;
        this.corePayrollMgmtApiProvider = provider8;
        this.payrollApiProvider = provider9;
        this.permissionUtilProvider = provider10;
        this.paysheetCacheProvider = provider11;
        this.searchViewModelProvider = provider12;
        this.quickSearchViewModelProvider = provider13;
        this.attachmentServiceProvider = provider14;
        this.settingsServiceProvider = provider15;
        this.assetManagerProvider = provider16;
        this.pendoServiceProvider = provider17;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PaysheetActivity paysheetActivity) {
        BaseActivity_MembersInjector.injectAppDialog(paysheetActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(paysheetActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(paysheetActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(paysheetActivity, this.analyticsServiceProvider.get());
        injectAppViewModel(paysheetActivity, this.appViewModelProvider.get());
        injectFsCache(paysheetActivity, this.fsCacheProvider.get());
        injectWorkfileService(paysheetActivity, this.workfileServiceProvider.get());
        injectCorePayrollMgmtApiProvider(paysheetActivity, this.corePayrollMgmtApiProvider.get());
        injectPayrollApiProvider(paysheetActivity, this.payrollApiProvider.get());
        injectPermissionUtil(paysheetActivity, this.permissionUtilProvider.get());
        injectPaysheetCache(paysheetActivity, this.paysheetCacheProvider.get());
        injectSearchViewModel(paysheetActivity, this.searchViewModelProvider.get());
        injectQuickSearchViewModel(paysheetActivity, this.quickSearchViewModelProvider.get());
        injectAttachmentService(paysheetActivity, this.attachmentServiceProvider.get());
        injectSettingsService(paysheetActivity, this.settingsServiceProvider.get());
        injectAssetManager(paysheetActivity, this.assetManagerProvider.get());
        injectPendoService(paysheetActivity, this.pendoServiceProvider.get());
    }

    public static MembersInjector<PaysheetActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<AppViewModel> provider5, Provider<SecureFileSystemCache<?>> provider6, Provider<IWorkfileService> provider7, Provider<OneCoreApiProvider> provider8, Provider<HRPayrollManagementApiProvider> provider9, Provider<PermissionUtil> provider10, Provider<PaysheetCache> provider11, Provider<WorkfileSearchViewModel> provider12, Provider<QuickSearchViewModel> provider13, Provider<AttachmentService> provider14, Provider<UserSettingsService> provider15, Provider<AssetManager> provider16, Provider<IAndroidPendoService> provider17) {
        return new PaysheetActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17);
    }

    public static void injectAppViewModel(PaysheetActivity paysheetActivity, AppViewModel appViewModel) {
        paysheetActivity.appViewModel = appViewModel;
    }

    public static void injectFsCache(PaysheetActivity paysheetActivity, SecureFileSystemCache<?> secureFileSystemCache) {
        paysheetActivity.fsCache = secureFileSystemCache;
    }

    public static void injectWorkfileService(PaysheetActivity paysheetActivity, IWorkfileService iWorkfileService) {
        paysheetActivity.workfileService = iWorkfileService;
    }

    public static void injectCorePayrollMgmtApiProvider(PaysheetActivity paysheetActivity, OneCoreApiProvider oneCoreApiProvider) {
        paysheetActivity.corePayrollMgmtApiProvider = oneCoreApiProvider;
    }

    public static void injectPayrollApiProvider(PaysheetActivity paysheetActivity, HRPayrollManagementApiProvider hRPayrollManagementApiProvider) {
        paysheetActivity.payrollApiProvider = hRPayrollManagementApiProvider;
    }

    public static void injectPermissionUtil(PaysheetActivity paysheetActivity, PermissionUtil permissionUtil) {
        paysheetActivity.permissionUtil = permissionUtil;
    }

    public static void injectPaysheetCache(PaysheetActivity paysheetActivity, PaysheetCache paysheetCache) {
        paysheetActivity.paysheetCache = paysheetCache;
    }

    public static void injectSearchViewModel(PaysheetActivity paysheetActivity, WorkfileSearchViewModel workfileSearchViewModel) {
        paysheetActivity.searchViewModel = workfileSearchViewModel;
    }

    public static void injectQuickSearchViewModel(PaysheetActivity paysheetActivity, QuickSearchViewModel quickSearchViewModel) {
        paysheetActivity.quickSearchViewModel = quickSearchViewModel;
    }

    public static void injectAttachmentService(PaysheetActivity paysheetActivity, AttachmentService attachmentService) {
        paysheetActivity.attachmentService = attachmentService;
    }

    public static void injectSettingsService(PaysheetActivity paysheetActivity, UserSettingsService userSettingsService) {
        paysheetActivity.settingsService = userSettingsService;
    }

    public static void injectAssetManager(PaysheetActivity paysheetActivity, AssetManager assetManager) {
        paysheetActivity.assetManager = assetManager;
    }

    public static void injectPendoService(PaysheetActivity paysheetActivity, IAndroidPendoService iAndroidPendoService) {
        paysheetActivity.pendoService = iAndroidPendoService;
    }
}
