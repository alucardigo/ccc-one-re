package com.cccis.cccone.app.camera.fusionai;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.cccis.cccone.app.camera.CameraLaunchParameters;
import com.cccis.cccone.app.camera.IPhotoCaptureContext;
import com.cccis.cccone.app.camera.RFCameraActivityKt;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivityKt;
import com.cccis.framework.camera.CameraActivityKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileFusionAICameraActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a.\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {WorkfileFusionAICameraActivityKt.EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID, "", "PHOTO_VIEWER_TRANSITION_DURATION_MS", "", "createWorkfileFusionAICameraIntent", "Landroid/content/Intent;", "Landroid/content/Context;", "launchParameters", "Lcom/cccis/cccone/app/camera/CameraLaunchParameters;", "startWorkfileFusionAICameraActivity", "", "Landroid/app/Activity;", "workfileId", "", "outputUri", "Landroid/net/Uri;", "requestCode", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAICameraActivityKt {
    public static final String EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID = "EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID";
    private static final int PHOTO_VIEWER_TRANSITION_DURATION_MS = 500;

    public static final Intent createWorkfileFusionAICameraIntent(Context context, CameraLaunchParameters launchParameters) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(launchParameters, "launchParameters");
        Intent intent = new Intent(context, (Class<?>) WorkfileFusionAICameraActivity.class);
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

    public static /* synthetic */ void startWorkfileFusionAICameraActivity$default(Activity activity, CameraLaunchParameters cameraLaunchParameters, long j, Uri uri, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            uri = null;
        }
        startWorkfileFusionAICameraActivity(activity, cameraLaunchParameters, j, uri, i);
    }

    public static final void startWorkfileFusionAICameraActivity(Activity activity, CameraLaunchParameters launchParameters, long j, Uri uri, int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(launchParameters, "launchParameters");
        Intent intentCreateWorkfileFusionAICameraIntent = createWorkfileFusionAICameraIntent(activity, launchParameters);
        intentCreateWorkfileFusionAICameraIntent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, j);
        if (uri != null) {
            intentCreateWorkfileFusionAICameraIntent.putExtra("output", uri);
        }
        activity.startActivityForResult(intentCreateWorkfileFusionAICameraIntent, i);
    }
}
