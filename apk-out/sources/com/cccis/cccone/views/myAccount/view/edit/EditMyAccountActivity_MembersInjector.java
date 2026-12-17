package com.cccis.cccone.views.myAccount.view.edit;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import com.squareup.otto.Bus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditMyAccountActivity_MembersInjector implements MembersInjector<EditMyAccountActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<MyAccountCache> cacheProvider;
    private final Provider<NetworkConnectivityService> connectivityServiceProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<StatesList> statesProvider;
    private final Provider<IWorkerService> workerServiceProvider;

    private EditMyAccountActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkerService> provider5, Provider<AppViewModel> provider6, Provider<NetworkConnectivityService> provider7, Provider<MyAccountCache> provider8, Provider<StatesList> provider9, Provider<Bus> provider10) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.workerServiceProvider = provider5;
        this.appViewModelProvider = provider6;
        this.connectivityServiceProvider = provider7;
        this.cacheProvider = provider8;
        this.statesProvider = provider9;
        this.eventBusProvider = provider10;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(EditMyAccountActivity editMyAccountActivity) {
        BaseActivity_MembersInjector.injectAppDialog(editMyAccountActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(editMyAccountActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(editMyAccountActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(editMyAccountActivity, this.analyticsServiceProvider.get());
        injectWorkerService(editMyAccountActivity, this.workerServiceProvider.get());
        injectAppViewModel(editMyAccountActivity, this.appViewModelProvider.get());
        injectConnectivityService(editMyAccountActivity, this.connectivityServiceProvider.get());
        injectCache(editMyAccountActivity, this.cacheProvider.get());
        injectStates(editMyAccountActivity, this.statesProvider.get());
        injectEventBus(editMyAccountActivity, this.eventBusProvider.get());
    }

    public static MembersInjector<EditMyAccountActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<IWorkerService> provider5, Provider<AppViewModel> provider6, Provider<NetworkConnectivityService> provider7, Provider<MyAccountCache> provider8, Provider<StatesList> provider9, Provider<Bus> provider10) {
        return new EditMyAccountActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectWorkerService(EditMyAccountActivity editMyAccountActivity, IWorkerService iWorkerService) {
        editMyAccountActivity.workerService = iWorkerService;
    }

    public static void injectAppViewModel(EditMyAccountActivity editMyAccountActivity, AppViewModel appViewModel) {
        editMyAccountActivity.appViewModel = appViewModel;
    }

    public static void injectConnectivityService(EditMyAccountActivity editMyAccountActivity, NetworkConnectivityService networkConnectivityService) {
        editMyAccountActivity.connectivityService = networkConnectivityService;
    }

    public static void injectCache(EditMyAccountActivity editMyAccountActivity, MyAccountCache myAccountCache) {
        editMyAccountActivity.cache = myAccountCache;
    }

    public static void injectStates(EditMyAccountActivity editMyAccountActivity, StatesList statesList) {
        editMyAccountActivity.states = statesList;
    }

    public static void injectEventBus(EditMyAccountActivity editMyAccountActivity, Bus bus) {
        editMyAccountActivity.eventBus = bus;
    }
}
