package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailFactory;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase_MembersInjector;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class SopItemDetailActivity_MembersInjector implements MembersInjector<SopItemDetailActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<SopItemDetailFactory> factoryProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkServiceProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private SopItemDetailActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<SopItemDetailFactory> provider6, Provider<NetworkConnectivityService> provider7) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workfileRepositoryProvider = provider5;
        this.factoryProvider = provider6;
        this.networkServiceProvider = provider7;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SopItemDetailActivity sopItemDetailActivity) {
        BaseActivity_MembersInjector.injectAppDialog(sopItemDetailActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(sopItemDetailActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(sopItemDetailActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(sopItemDetailActivity, this.analyticsServiceProvider.get());
        WorkfileActivityBase_MembersInjector.injectWorkfileRepository(sopItemDetailActivity, this.workfileRepositoryProvider.get());
        injectFactory(sopItemDetailActivity, this.factoryProvider.get());
        injectNetworkService(sopItemDetailActivity, this.networkServiceProvider.get());
    }

    public static MembersInjector<SopItemDetailActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkfileRepository> provider5, Provider<SopItemDetailFactory> provider6, Provider<NetworkConnectivityService> provider7) {
        return new SopItemDetailActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectFactory(SopItemDetailActivity sopItemDetailActivity, SopItemDetailFactory sopItemDetailFactory) {
        sopItemDetailActivity.factory = sopItemDetailFactory;
    }

    public static void injectNetworkService(SopItemDetailActivity sopItemDetailActivity, NetworkConnectivityService networkConnectivityService) {
        sopItemDetailActivity.networkService = networkConnectivityService;
    }
}
