package com.cccis.cccone.views.workFile.common;

import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileCommonModule_Companion_ProvidePhotosManagerFactory implements Factory<IWorkfilePhotoManager> {
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AttachmentService> attachmentServiceProvider;
    private final Provider<Dispatcher> dispatcherProvider;
    private final Provider<EstimatingSessionManager> eaasSessionManagerProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<Lifecycle> lifecycleProvider;
    private final Provider<NetworkConnectivityService> networkConnectivityServiceProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;

    private WorkfileCommonModule_Companion_ProvidePhotosManagerFactory(Provider<AttachmentService> provider, Provider<NetworkConnectivityService> provider2, Provider<Bus> provider3, Provider<IWorkfileBusinessLogic> provider4, Provider<Dispatcher> provider5, Provider<ApplicationDialog> provider6, Provider<AppViewModel> provider7, Provider<Lifecycle> provider8, Provider<EstimatingSessionManager> provider9) {
        this.attachmentServiceProvider = provider;
        this.networkConnectivityServiceProvider = provider2;
        this.eventBusProvider = provider3;
        this.workfileBusinessLogicProvider = provider4;
        this.dispatcherProvider = provider5;
        this.appDialogProvider = provider6;
        this.appViewModelProvider = provider7;
        this.lifecycleProvider = provider8;
        this.eaasSessionManagerProvider = provider9;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IWorkfilePhotoManager get() {
        return providePhotosManager(this.attachmentServiceProvider.get(), this.networkConnectivityServiceProvider.get(), this.eventBusProvider.get(), this.workfileBusinessLogicProvider.get(), this.dispatcherProvider.get(), this.appDialogProvider.get(), this.appViewModelProvider.get(), this.lifecycleProvider.get(), this.eaasSessionManagerProvider.get());
    }

    public static WorkfileCommonModule_Companion_ProvidePhotosManagerFactory create(Provider<AttachmentService> provider, Provider<NetworkConnectivityService> provider2, Provider<Bus> provider3, Provider<IWorkfileBusinessLogic> provider4, Provider<Dispatcher> provider5, Provider<ApplicationDialog> provider6, Provider<AppViewModel> provider7, Provider<Lifecycle> provider8, Provider<EstimatingSessionManager> provider9) {
        return new WorkfileCommonModule_Companion_ProvidePhotosManagerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static IWorkfilePhotoManager providePhotosManager(AttachmentService attachmentService, NetworkConnectivityService networkConnectivityService, Bus bus, IWorkfileBusinessLogic iWorkfileBusinessLogic, Dispatcher dispatcher, ApplicationDialog applicationDialog, AppViewModel appViewModel, Lifecycle lifecycle, EstimatingSessionManager estimatingSessionManager) {
        return (IWorkfilePhotoManager) Preconditions.checkNotNullFromProvides(WorkfileCommonModule.INSTANCE.providePhotosManager(attachmentService, networkConnectivityService, bus, iWorkfileBusinessLogic, dispatcher, applicationDialog, appViewModel, lifecycle, estimatingSessionManager));
    }
}
