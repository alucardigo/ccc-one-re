package com.cccis.cccone.views.workFile.photoCapture;

import androidx.appcompat.app.AppCompatActivity;
import com.cccis.cccone.app.camera.CameraFactory;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileCameraComponent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Subcomponent(modules = {WorkfileCommonModule.class})
@ViewScope
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0002\u0014\u0015J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/WorkfileCameraComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "instance", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraFragment;", "Lcom/cccis/cccone/app/camera/fusionai/WorkfileFusionAICameraActivity;", "Lcom/cccis/cccone/app/camera/CameraFactory;", "Lcom/cccis/framework/camera/ui/thumbnails/CameraThumbnailsFragment;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraFragment;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "photoProcessor", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "photoUploader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "Factory", "Graph", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkfileCameraComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Graph, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: WorkfileCameraComponent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/WorkfileCameraComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfileCameraComponent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "captureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        WorkfileCameraComponent create(@BindsInstance AppCompatActivity activity, @BindsInstance WorkFile workfile, @BindsInstance WorkfilePhotoCaptureContext captureContext);
    }

    IEstimatingService estimatingService();

    void inject(CameraFactory instance);

    void inject(WorkfileFusionAICameraActivity instance);

    void inject(FastPhotoCameraFragment instance);

    void inject(FastPhotoCaptureItemModel instance);

    void inject(WorkfileCameraFragment instance);

    void inject(CameraThumbnailsFragment instance);

    IPhotoProcessor photoProcessor();

    IPhotoUploader photoUploader();

    IWorkfileBusinessLogic workfileBusinessLogic();

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent$Graph, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkfileCameraComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/WorkfileCameraComponent$Graph;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfileCameraComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, WorkfileCameraComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof FastPhotoCameraFragment) {
                component.inject((FastPhotoCameraFragment) instance);
                return;
            }
            if (instance instanceof FastPhotoCaptureItemModel) {
                component.inject((FastPhotoCaptureItemModel) instance);
                return;
            }
            if (instance instanceof WorkfileFusionAICameraActivity) {
                component.inject((WorkfileFusionAICameraActivity) instance);
                return;
            }
            if (instance instanceof WorkfileCameraFragment) {
                component.inject((WorkfileCameraFragment) instance);
                return;
            }
            if (instance instanceof CameraFactory) {
                component.inject((CameraFactory) instance);
            } else if (instance instanceof CameraThumbnailsFragment) {
                component.inject((CameraThumbnailsFragment) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
