package com.cccis.cccone.views.workFile.photoViewer.presenter;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfilePhotoViewerPresenter_Factory implements Factory<WorkfilePhotoViewerPresenter> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<CameraParameterCache> cameraParameterCacheProvider;
    private final Provider<Lifecycle> lifecycleProvider;
    private final Provider<IPermissionManager> permissionManagerProvider;
    private final Provider<IPhotoCaptureControllerFactory> photoCaptureControllerFactoryProvider;
    private final Provider<IWorkfilePhotoManager> photosControllerProvider;
    private final Provider<ActivityViewController<Activity, View>> viewControllerContextProvider;
    private final Provider<WorkfilePhotoViewerViewModel> viewModelProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;

    private WorkfilePhotoViewerPresenter_Factory(Provider<IWorkfilePhotoManager> provider, Provider<IPhotoCaptureControllerFactory> provider2, Provider<ApplicationDialog> provider3, Provider<ActivityViewController<Activity, View>> provider4, Provider<WorkfilePhotoViewerViewModel> provider5, Provider<IWorkfileBusinessLogic> provider6, Provider<IAnalyticsService> provider7, Provider<Lifecycle> provider8, Provider<CameraParameterCache> provider9, Provider<IPermissionManager> provider10) {
        this.photosControllerProvider = provider;
        this.photoCaptureControllerFactoryProvider = provider2;
        this.appDialogProvider = provider3;
        this.viewControllerContextProvider = provider4;
        this.viewModelProvider = provider5;
        this.workfileBusinessLogicProvider = provider6;
        this.analyticsServiceProvider = provider7;
        this.lifecycleProvider = provider8;
        this.cameraParameterCacheProvider = provider9;
        this.permissionManagerProvider = provider10;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfilePhotoViewerPresenter get() {
        return newInstance(this.photosControllerProvider.get(), this.photoCaptureControllerFactoryProvider.get(), this.appDialogProvider.get(), this.viewControllerContextProvider.get(), this.viewModelProvider.get(), this.workfileBusinessLogicProvider.get(), this.analyticsServiceProvider.get(), this.lifecycleProvider.get(), this.cameraParameterCacheProvider.get(), this.permissionManagerProvider.get());
    }

    public static WorkfilePhotoViewerPresenter_Factory create(Provider<IWorkfilePhotoManager> provider, Provider<IPhotoCaptureControllerFactory> provider2, Provider<ApplicationDialog> provider3, Provider<ActivityViewController<Activity, View>> provider4, Provider<WorkfilePhotoViewerViewModel> provider5, Provider<IWorkfileBusinessLogic> provider6, Provider<IAnalyticsService> provider7, Provider<Lifecycle> provider8, Provider<CameraParameterCache> provider9, Provider<IPermissionManager> provider10) {
        return new WorkfilePhotoViewerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static WorkfilePhotoViewerPresenter newInstance(IWorkfilePhotoManager iWorkfilePhotoManager, IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory, ApplicationDialog applicationDialog, ActivityViewController<Activity, View> activityViewController, WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel, IWorkfileBusinessLogic iWorkfileBusinessLogic, IAnalyticsService iAnalyticsService, Lifecycle lifecycle, CameraParameterCache cameraParameterCache, IPermissionManager iPermissionManager) {
        return new WorkfilePhotoViewerPresenter(iWorkfilePhotoManager, iPhotoCaptureControllerFactory, applicationDialog, activityViewController, workfilePhotoViewerViewModel, iWorkfileBusinessLogic, iAnalyticsService, lifecycle, cameraParameterCache, iPermissionManager);
    }
}
