package com.cccis.cccone.views.workFile.photoViewer;

import androidx.appcompat.app.AppCompatActivity;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.odometer.WorkfileOdometerDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModelFactory;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerController;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerFragment;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoGalleryComponent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Subcomponent(modules = {WorkfilePhotoGalleryModule.class, WorkfileCommonModule.class})
@ViewScope
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0013H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0015H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0016H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0017H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0018H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0019H&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001aH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001bH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001cH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "presenter", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "getPresenter", "()Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "inject", "", "instance", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerActivity;", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerController;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerFragment;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotosController;", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModelFactory;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/odometer/WorkfileOdometerDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfileFuelDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewModel;", "Factory", "Graph", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkfilePhotoGalleryComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Graph, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: WorkfilePhotoGalleryComponent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryComponent;", "viewModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "viewControllerContext", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        WorkfilePhotoGalleryComponent create(@BindsInstance WorkfilePhotoViewerViewModel viewModel, @BindsInstance WorkFile workfile, @BindsInstance AppCompatActivity activity, @BindsInstance WorkfilePhotoViewerController viewControllerContext);
    }

    IWorkfilePhotoViewerPresenter getPresenter();

    IWorkfileBusinessLogic getWorkfileBusinessLogic();

    WorkfileViewModel getWorkfileViewModel();

    void inject(IWorkfileBusinessLogic instance);

    void inject(WorkfilePhotosController instance);

    void inject(WorkfilePhotoCaptureController instance);

    void inject(WorkfileFuelDetailViewModel instance);

    void inject(WorkfileLabelPhotoDetailViewModel instance);

    void inject(WorkfileLicensePlatePhotoDetailViewModel instance);

    void inject(WorkfileOdometerDetailViewModel instance);

    void inject(WorkfilePhotoDetailViewModelFactory instance);

    void inject(WorkfilePhotoViewerActivity instance);

    void inject(WorkfilePhotoViewerController instance);

    void inject(WorkfilePhotoViewerFragment instance);

    void inject(IWorkfilePhotoViewerPresenter instance);

    void inject(WorkfilePhotoViewerViewModel instance);

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent$Graph, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkfilePhotoGalleryComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryComponent$Graph;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/workFile/photoViewer/WorkfilePhotoGalleryComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, WorkfilePhotoGalleryComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof WorkfilePhotoViewerActivity) {
                component.inject((WorkfilePhotoViewerActivity) instance);
                return;
            }
            if (instance instanceof WorkfilePhotoViewerViewModel) {
                component.inject((WorkfilePhotoViewerViewModel) instance);
                return;
            }
            if (instance instanceof WorkfilePhotoViewerController) {
                component.inject((WorkfilePhotoViewerController) instance);
                return;
            }
            if (instance instanceof WorkfilePhotoViewerFragment) {
                component.inject((WorkfilePhotoViewerFragment) instance);
                return;
            }
            if (instance instanceof WorkfilePhotoCaptureController) {
                component.inject((WorkfilePhotoCaptureController) instance);
                return;
            }
            if (instance instanceof WorkfilePhotosController) {
                component.inject((WorkfilePhotosController) instance);
                return;
            }
            if (instance instanceof WorkfilePhotoDetailViewModelFactory) {
                component.inject((WorkfilePhotoDetailViewModelFactory) instance);
                return;
            }
            if (instance instanceof WorkfileLicensePlatePhotoDetailViewModel) {
                component.inject((WorkfileLicensePlatePhotoDetailViewModel) instance);
                return;
            }
            if (instance instanceof WorkfileOdometerDetailViewModel) {
                component.inject((WorkfileOdometerDetailViewModel) instance);
                return;
            }
            if (instance instanceof WorkfileFuelDetailViewModel) {
                component.inject((WorkfileFuelDetailViewModel) instance);
                return;
            }
            if (instance instanceof WorkfileLabelPhotoDetailViewModel) {
                component.inject((WorkfileLabelPhotoDetailViewModel) instance);
                return;
            }
            if (instance instanceof IWorkfilePhotoViewerPresenter) {
                component.inject((IWorkfilePhotoViewerPresenter) instance);
            } else if (instance instanceof IWorkfileBusinessLogic) {
                component.inject((IWorkfileBusinessLogic) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
