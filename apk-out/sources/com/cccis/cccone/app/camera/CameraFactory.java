package com.cccis.cccone.app.camera;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity;
import com.cccis.cccone.app.photoCapture.MultiPhotoCaptureContext;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraActivity;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCaptureContext;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.photoCapture.CameraType;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivityKt;
import com.cccis.framework.camera.CameraActivityKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0014\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0014\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0014\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/app/camera/CameraFactory;", "", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "<init>", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "createCameraIntent", "Landroid/content/Intent;", "parentActivity", "Landroid/app/Activity;", "launchParameters", "Lcom/cccis/cccone/app/camera/CameraLaunchParameters;", "isWorkfileFusionAICamera", "", "createCustomIntent", "getCaptureActivityType", "Ljava/lang/Class;", "getFusionAIEnabledCaptureActivityType", "getLegacyCaptureActivityType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraFactory {
    public static final int $stable = 8;
    private final IClientFeatureService clientFeatureService;

    @Inject
    public CameraFactory(IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        this.clientFeatureService = clientFeatureService;
    }

    public final Intent createCameraIntent(Activity parentActivity, CameraLaunchParameters launchParameters) {
        Intrinsics.checkNotNullParameter(parentActivity, "parentActivity");
        Intrinsics.checkNotNullParameter(launchParameters, "launchParameters");
        return createCustomIntent(parentActivity, launchParameters);
    }

    public final boolean isWorkfileFusionAICamera(CameraLaunchParameters launchParameters) {
        Intrinsics.checkNotNullParameter(launchParameters, "launchParameters");
        return Intrinsics.areEqual(getCaptureActivityType(launchParameters), WorkfileFusionAICameraActivity.class);
    }

    private final Intent createCustomIntent(Activity parentActivity, CameraLaunchParameters launchParameters) {
        Intent intent = new Intent(parentActivity, getCaptureActivityType(launchParameters));
        intent.addFlags(67108864);
        intent.putExtra(CameraActivityKt.EXTRA_MULTI_SHOT, launchParameters.getIsMultiShot());
        intent.putExtra(RFCameraActivityKt.EXTRA_MAX_PHOTOS, launchParameters.getMaxPhotos());
        intent.putExtra(CameraActivityKt.EXTRA_DISPLAY_THUMBNAILS, launchParameters.getShouldDisplayThumbnails());
        intent.putExtra(CameraActivityKt.EXTRA_PHOTO_TITLE, launchParameters.getImageLabel());
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, launchParameters.getWorkfileId());
        intent.putExtra(RFCameraActivityKt.EXTRA_USE_FRONT_CAMERA, launchParameters.getCaptureContext().getUseFrontCamera());
        IPhotoCaptureContext captureContext = launchParameters.getCaptureContext();
        Intrinsics.checkNotNull(captureContext, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra(WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT, (Parcelable) captureContext);
        return intent;
    }

    private final Class<?> getCaptureActivityType(CameraLaunchParameters launchParameters) {
        if (FusionAIUtil.isFusionAIPhotoFeatureEnabled(this.clientFeatureService)) {
            return getFusionAIEnabledCaptureActivityType(launchParameters);
        }
        return getLegacyCaptureActivityType(launchParameters);
    }

    private final Class<?> getFusionAIEnabledCaptureActivityType(CameraLaunchParameters launchParameters) {
        if (launchParameters.getCaptureContext() instanceof MultiPhotoCaptureContext) {
            return RFCameraActivity.class;
        }
        if ((launchParameters.getCaptureContext() instanceof WorkfilePhotoCaptureContext) && ((WorkfilePhotoCaptureContext) launchParameters.getCaptureContext()).getCameraType() == CameraType.FusionAI) {
            return WorkfileFusionAICameraActivity.class;
        }
        return launchParameters.getCaptureContext() instanceof FastPhotoCaptureContext ? FastPhotoCameraActivity.class : getLegacyCaptureActivityType(launchParameters);
    }

    private final Class<?> getLegacyCaptureActivityType(CameraLaunchParameters launchParameters) {
        if (launchParameters.getCaptureContext() instanceof MultiPhotoCaptureContext) {
            return RFCameraActivity.class;
        }
        if (launchParameters.getCaptureContext() instanceof FastPhotoCaptureContext) {
            return FastPhotoCameraActivity.class;
        }
        return launchParameters.getIsMultiShot() ? WorkfileCameraActivity.class : RFCameraActivity.class;
    }
}
