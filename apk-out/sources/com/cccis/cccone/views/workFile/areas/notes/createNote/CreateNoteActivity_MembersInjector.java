package com.cccis.cccone.views.workFile.areas.notes.createNote;

import com.cccis.cccone.services.workfile.INotesServiceFactory;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreateNoteActivity_MembersInjector implements MembersInjector<CreateNoteActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<NetworkConnectivityService> networkServiceProvider;
    private final Provider<INotesServiceFactory> notesServiceFactoryProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;

    private CreateNoteActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<NetworkConnectivityService> provider5, Provider<INotesServiceFactory> provider6) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.networkServiceProvider = provider5;
        this.notesServiceFactoryProvider = provider6;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CreateNoteActivity createNoteActivity) {
        BaseActivity_MembersInjector.injectAppDialog(createNoteActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(createNoteActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(createNoteActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(createNoteActivity, this.analyticsServiceProvider.get());
        injectNetworkService(createNoteActivity, this.networkServiceProvider.get());
        injectNotesServiceFactory(createNoteActivity, this.notesServiceFactoryProvider.get());
    }

    public static MembersInjector<CreateNoteActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<NetworkConnectivityService> provider5, Provider<INotesServiceFactory> provider6) {
        return new CreateNoteActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static void injectNetworkService(CreateNoteActivity createNoteActivity, NetworkConnectivityService networkConnectivityService) {
        createNoteActivity.networkService = networkConnectivityService;
    }

    public static void injectNotesServiceFactory(CreateNoteActivity createNoteActivity, INotesServiceFactory iNotesServiceFactory) {
        createNoteActivity.notesServiceFactory = iNotesServiceFactory;
    }
}
