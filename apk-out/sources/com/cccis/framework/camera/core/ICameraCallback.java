package com.cccis.framework.camera.core;

import androidx.core.app.NotificationCompat;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J)\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&J\u0014\u0010\u000e\u001a\u00020\u00032\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011H&J\u0014\u0010\u0012\u001a\u00020\u00032\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001aH&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/core/ICameraCallback;", "", "onCameraClosed", "", "cameraId", "", "onCameraOpened", "isFlashSupported", "", "shouldResetZoom", "(IZLjava/lang/Boolean;)V", "onCameraReadyForPreview", "onCameraPreviewingStateChanged", "isPreviewing", "onCameraFailedInitialization", NotificationCompat.CATEGORY_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "onCameraError", "onCameraCaptureStateChanged", "captureState", "Lcom/cccis/framework/camera/core/CameraCaptureState;", "onFocusStateChanged", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/framework/camera/core/CameraFocusState;", "onShutterStateChanged", "Lcom/cccis/framework/camera/core/ShutterState;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraCallback {
    void onCameraCaptureStateChanged(CameraCaptureState captureState);

    void onCameraClosed(int cameraId);

    void onCameraError(Exception err);

    void onCameraFailedInitialization(Exception err);

    void onCameraOpened(int cameraId, boolean isFlashSupported, Boolean shouldResetZoom);

    void onCameraPreviewingStateChanged(boolean isPreviewing);

    void onCameraReadyForPreview();

    void onFocusStateChanged(CameraFocusState state);

    void onShutterStateChanged(ShutterState state);

    /* JADX INFO: compiled from: ICamera.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onCameraOpened$default(ICameraCallback iCameraCallback, int i, boolean z, Boolean bool, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCameraOpened");
        }
        if ((i2 & 4) != 0) {
            bool = null;
        }
        iCameraCallback.onCameraOpened(i, z, bool);
    }
}
