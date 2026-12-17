package com.cccis.framework.camera.core;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u00020\u00032\n\u0010\n\u001a\u00060\u000bj\u0002`\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0011H&J)\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/core/ICameraControllerDelegate;", "", "onAutoFocusReset", "", "onAutoFocusStateChanged", "focusState", "Lcom/cccis/framework/camera/core/CameraFocusState;", "onCameraReadyForPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCameraError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onCameraCaptureStateChanged", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/framework/camera/core/CameraCaptureState;", "onShutterStateChanged", "Lcom/cccis/framework/camera/core/ShutterState;", "onCameraOpened", "cameraId", "", "isFlashSupported", "", "shouldResetZoom", "(IZLjava/lang/Boolean;)V", "onCameraClosed", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraControllerDelegate {
    void onAutoFocusReset();

    void onAutoFocusStateChanged(CameraFocusState focusState);

    void onCameraCaptureStateChanged(CameraCaptureState state);

    void onCameraClosed(int cameraId);

    void onCameraError(Exception ex);

    void onCameraOpened(int cameraId, boolean isFlashSupported, Boolean shouldResetZoom);

    Object onCameraReadyForPreview(Continuation<? super Unit> continuation);

    void onShutterStateChanged(ShutterState state);

    /* JADX INFO: compiled from: ICamera.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onCameraOpened$default(ICameraControllerDelegate iCameraControllerDelegate, int i, boolean z, Boolean bool, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCameraOpened");
        }
        if ((i2 & 4) != 0) {
            bool = null;
        }
        iCameraControllerDelegate.onCameraOpened(i, z, bool);
    }
}
