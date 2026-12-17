package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.cccis.cccone.R;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModelFactory;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivityKt;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCameraActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0014J\b\u0010\u0015\u001a\u00020\u000eH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraActivity;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraActivity;", "<init>", "()V", "fastPhotoFragment", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraFragment;", "layoutResourceID", "", "getLayoutResourceID", "()I", "backPressedCallback", "com/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "onDonePressed", "updateActivityResult", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCameraActivity extends WorkfileCameraActivity {
    public static final int $stable = 8;
    private FastPhotoCameraFragment fastPhotoFragment;
    private final int layoutResourceID = R.layout.activity_workfile_fast_photo_camera;
    private final FastPhotoCameraActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            FastPhotoCameraFragment fastPhotoCameraFragment = this.this$0.fastPhotoFragment;
            if (fastPhotoCameraFragment != null) {
                fastPhotoCameraFragment.onCancelFastPhotoCapture();
            }
        }
    };

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity, com.cccis.framework.camera.CameraActivity
    protected int getLayoutResourceID() {
        return this.layoutResourceID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity, com.cccis.framework.camera.CameraActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        CCCOneApplication.INSTANCE.getCCCOneApplication(this).registerPhotoCaptureActivityType(getClass());
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity, com.cccis.framework.camera.CameraActivity, androidx.fragment.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onAttachFragment(fragment);
        if (fragment instanceof FastPhotoCameraFragment) {
            FastPhotoCameraFragment fastPhotoCameraFragment = (FastPhotoCameraFragment) fragment;
            WorkFileModel value = fastPhotoCameraFragment.getWorkfileBusinessLogic().getWorkfileState().getValue();
            Intrinsics.checkNotNull(value);
            List<WorkFileAttachment> attachments = value.getAttachments();
            Boolean boolIsPrimary = fastPhotoCameraFragment.getCaptureContext().getIsPrimary();
            FastPhotoCaptureViewModel fastPhotoCaptureViewModel = (FastPhotoCaptureViewModel) ViewModelProviders.of(this, new FastPhotoCaptureViewModelFactory(attachments, boolIsPrimary != null ? boolIsPrimary.booleanValue() : false, this, null, 8, null)).get(FastPhotoCaptureViewModel.class);
            Iterator<T> it = fastPhotoCaptureViewModel.getFastPhotoItems().iterator();
            while (it.hasNext()) {
                inject((FastPhotoCaptureItemModel) it.next(), getDaggerComponent());
            }
            fastPhotoCameraFragment.setViewModel(fastPhotoCaptureViewModel);
            this.fastPhotoFragment = fastPhotoCameraFragment;
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity, com.cccis.framework.camera.CameraActivity
    protected void onDonePressed() {
        FastPhotoCameraFragment fastPhotoCameraFragment = this.fastPhotoFragment;
        if (fastPhotoCameraFragment != null) {
            fastPhotoCameraFragment.onCancelFastPhotoCapture();
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity
    public void updateActivityResult() {
        WorkfileCameraFragment cameraFragment = getCameraFragment();
        if (cameraFragment != null) {
            WorkFileModel value = cameraFragment.getWorkfileBusinessLogic().getWorkfileState().getValue();
            Intrinsics.checkNotNull(value);
            String strSerialize = new JsonSerializer().serialize(value.getAttachments());
            Intent intent = new Intent();
            intent.putExtra(WorkfileCameraActivityKt.WORKFILE_CAMERA_ACTIVITY_RESULT, strSerialize);
            intent.putExtra(WorkfileCameraActivityKt.WORKFILE_CAMERA_NEW_PHOTOS_CAPTURED_QUANTITY, cameraFragment.getPhotosCaptured());
            intent.putExtra(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG, true);
            setResult(-1, intent);
            return;
        }
        setResult(0);
    }
}
