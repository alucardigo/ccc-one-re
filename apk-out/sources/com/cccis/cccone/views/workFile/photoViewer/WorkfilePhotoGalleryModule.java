package com.cccis.cccone.views.workFile.photoViewer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModelFactory;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerController;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoGalleryModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryModule;", "", "bindWorkfilePhotoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "impl", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureControllerFactory;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface WorkfilePhotoGalleryModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @ViewScope
    @Binds
    IPhotoCaptureControllerFactory bindWorkfilePhotoCaptureControllerFactory(PhotoCaptureControllerFactory impl);

    /* JADX INFO: compiled from: WorkfilePhotoGalleryModule.kt */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007JX\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryModule$Companion;", "", "<init>", "()V", "providePhotoDetailViewModelFactory", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModelFactory;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "providePhotoViewerPresenter", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "applicationDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "photoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "photosController", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "viewControllerContext", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerController;", "viewModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "cameraParameterCache", "Lcom/cccis/framework/camera/CameraParameterCache;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ViewScope
        public final WorkfilePhotoDetailViewModelFactory providePhotoDetailViewModelFactory(WorkFile workfile, AppCompatActivity activity, AppViewModel appViewModel) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            String defaultLicenseStateCode = appViewModel.getDefaultLicenseStateCode();
            Intrinsics.checkNotNullExpressionValue(defaultLicenseStateCode, "getDefaultLicenseStateCode(...)");
            return new WorkfilePhotoDetailViewModelFactory(workfile.isCommunicating, appViewModel.isUserTechnician(), workfile.isCarwiseEnabled, workfile, activity, defaultLicenseStateCode);
        }

        @Provides
        @ViewScope
        public final IWorkfilePhotoViewerPresenter providePhotoViewerPresenter(ApplicationDialog applicationDialog, IPhotoCaptureControllerFactory photoCaptureControllerFactory, IWorkfilePhotoManager photosController, WorkfilePhotoViewerController viewControllerContext, WorkfilePhotoViewerViewModel viewModel, IWorkfileBusinessLogic workfileBusinessLogic, IAnalyticsService analyticsService, Lifecycle lifecycle, CameraParameterCache cameraParameterCache, IPermissionManager permissionManager) {
            Intrinsics.checkNotNullParameter(applicationDialog, "applicationDialog");
            Intrinsics.checkNotNullParameter(photoCaptureControllerFactory, "photoCaptureControllerFactory");
            Intrinsics.checkNotNullParameter(photosController, "photosController");
            Intrinsics.checkNotNullParameter(viewControllerContext, "viewControllerContext");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(cameraParameterCache, "cameraParameterCache");
            Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
            return new WorkfilePhotoViewerPresenter(photosController, photoCaptureControllerFactory, applicationDialog, viewControllerContext, viewModel, workfileBusinessLogic, analyticsService, lifecycle, cameraParameterCache, permissionManager);
        }
    }
}
