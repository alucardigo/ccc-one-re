package com.cccis.cccone.app.ui.pdf;

import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PDFViewerActivity_MembersInjector implements MembersInjector<PDFViewerActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<SecureFileSystemCache<?>> fileSystemCacheProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;

    private PDFViewerActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<SecureFileSystemCache<?>> provider5) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.fileSystemCacheProvider = provider5;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PDFViewerActivity pDFViewerActivity) {
        BaseActivity_MembersInjector.injectAppDialog(pDFViewerActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(pDFViewerActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(pDFViewerActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(pDFViewerActivity, this.analyticsServiceProvider.get());
        injectFileSystemCache(pDFViewerActivity, this.fileSystemCacheProvider.get());
    }

    public static MembersInjector<PDFViewerActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<SecureFileSystemCache<?>> provider5) {
        return new PDFViewerActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectFileSystemCache(PDFViewerActivity pDFViewerActivity, SecureFileSystemCache<?> secureFileSystemCache) {
        pDFViewerActivity.fileSystemCache = secureFileSystemCache;
    }
}
